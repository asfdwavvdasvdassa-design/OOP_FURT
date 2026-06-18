package com.mycompany.bank_gui_app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AutomatedTellerWindow extends JFrame {
    private JTextField inputDataField;
    private JTextArea monitorOutputArea;

    public AutomatedTellerWindow() {
        super("ATM Window");

        // Ліва панель з кнопками
        JPanel leftNavigationPane = new JPanel();
        leftNavigationPane.setLayout(new BoxLayout(leftNavigationPane, BoxLayout.Y_AXIS));

        JButton checkBalanceBtn = new JButton("Get Balance");
        JButton processDepositBtn = new JButton("Deposit");
        JButton processWithdrawBtn = new JButton("Withdraw");

        leftNavigationPane.add(checkBalanceBtn);
        leftNavigationPane.add(Box.createVerticalStrut(10));
        leftNavigationPane.add(processDepositBtn);
        leftNavigationPane.add(Box.createVerticalStrut(10));
        leftNavigationPane.add(processWithdrawBtn);
        leftNavigationPane.add(Box.createVerticalStrut(20));

        // Поле для введення ID/PIN
        inputDataField = new JTextField(10);
        leftNavigationPane.add(inputDataField);

        // Цифрова клавіатура
        JPanel numericKeypadPanel = new JPanel(new GridLayout(4, 3, 5, 5));
        for (int numericVal = 1; numericVal <= 9; numericVal++) {
            int currentKeyDigit = numericVal;
            JButton digitButton = new JButton(String.valueOf(numericVal));
            digitButton.addActionListener(clickEvent -> inputDataField.setText(inputDataField.getText() + currentKeyDigit));
            numericKeypadPanel.add(digitButton);
        }
        JButton zeroKeyBtn = new JButton("0");
        zeroKeyBtn.addActionListener(clickEvent -> inputDataField.setText(inputDataField.getText() + "0"));
        JButton executeActionBtn = new JButton("ENTER");
        executeActionBtn.addActionListener(clickEvent -> verifyAndShowClientData());
        numericKeypadPanel.add(new JLabel(""));
        numericKeypadPanel.add(zeroKeyBtn);
        numericKeypadPanel.add(executeActionBtn);

        leftNavigationPane.add(Box.createVerticalStrut(10));
        leftNavigationPane.add(numericKeypadPanel);

        // Права панель для виводу інформації
        monitorOutputArea = new JTextArea(15, 30);
        monitorOutputArea.setEditable(false);
        monitorOutputArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPaneWrapper = new JScrollPane(monitorOutputArea);

        // Нижній статус
        JLabel systemStatusLabel = new JLabel("READY!");
        systemStatusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Основне розташування
        setLayout(new BorderLayout());
        add(leftNavigationPane, BorderLayout.WEST);
        add(scrollPaneWrapper, BorderLayout.CENTER);
        add(systemStatusLabel, BorderLayout.SOUTH);

        // Обробка кнопок
        checkBalanceBtn.addActionListener(clickEvent -> monitorOutputArea.setText("Баланс: $1522.0"));
        processDepositBtn.addActionListener(clickEvent -> monitorOutputArea.setText("Депозит виконано! Новий баланс: $2000.0"));
        processWithdrawBtn.addActionListener(clickEvent -> monitorOutputArea.setText("Зняття коштів виконано! Новий баланс: $1200.0"));

        // Налаштування вікна
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void verifyAndShowClientData() {
        String enteredPasscode = inputDataField.getText();
        if ("2569".equals(enteredPasscode)) {
            monitorOutputArea.setText("Client ID: 2\n"
                    + "Client name: Fox Mulder\n"
                    + "Account type: Checking\n"
                    + "Account Balance: $1522.0\n"
                    + "Account type: Checking\n"
                    + "Account Balance: $1497.0\n"
                    + "Account type: Checking\n"
                    + "Account Balance: $258496.0");
        } else {
            monitorOutputArea.setText("Невірний ID клієнта!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AutomatedTellerWindow::new);
    }
}