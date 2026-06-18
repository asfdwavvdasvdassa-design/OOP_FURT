package com.mycompany.pr_2_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClientDashboardFrame extends JFrame {
    private JComboBox<String> clientSelectionBox;
    private JTextArea logDisplayArea;
    private JButton displayDetailsBtn, generateSummaryBtn, appInfoBtn;

    public ClientDashboardFrame() {
        super("Клієнти MyBank");

        // Список клієнтів
        clientSelectionBox = new JComboBox<>(new String[]{
                "Іван Петренко",
                "Олена Коваль",
                "Михайло Сидоренко"
        });

        // Кнопки
        displayDetailsBtn = new JButton("Показати");
        generateSummaryBtn = new JButton("Звіт");
        appInfoBtn = new JButton("Про програму");

        // Текстове поле
        logDisplayArea = new JTextArea(12, 40);
        logDisplayArea.setEditable(false);
        logDisplayArea.setFont(new Font("Arial", Font.PLAIN, 14));

        // Верхня панель
        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        navigationPanel.add(clientSelectionBox);
        navigationPanel.add(displayDetailsBtn);
        navigationPanel.add(generateSummaryBtn);
        navigationPanel.add(appInfoBtn);

        // Додавання елементів у вікно
        setLayout(new BorderLayout());
        add(navigationPanel, BorderLayout.NORTH);
        add(new JScrollPane(logDisplayArea), BorderLayout.CENTER);

        // Обробка кнопки "Показати"
        displayDetailsBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent eventObj) {
                String selectedItemName = (String) clientSelectionBox.getSelectedItem();
                if ("Іван Петренко".equals(selectedItemName)) {
                    logDisplayArea.setText("Іван Петренко, клієнт #1\n"
                            + "------------------------------\n"
                            + "Рахунки:\n"
                            + "#0 - Поточний: 1500$, овердрафт: 200$\n"
                            + "#1 - Заощаджувальний: 1000$, відсоткова ставка: 5%\n\n"
                            + "Оберіть ім’я клієнта та натисніть кнопку 'Показати'.");
                } else if ("Олена Коваль".equals(selectedItemName)) {
                    logDisplayArea.setText("Олена Коваль, клієнт #2\n"
                            + "------------------------------\n"
                            + "Рахунки:\n"
                            + "#0 - Поточний: 2000$, овердрафт: 300$\n\n"
                            + "Оберіть ім’я клієнта та натисніть кнопку 'Показати'.");
                } else if ("Михайло Сидоренко".equals(selectedItemName)) {
                    logDisplayArea.setText("Михайло Сидоренко, клієнт #3\n"
                            + "------------------------------\n"
                            + "Рахунки:\n"
                            + "#0 - Заощаджувальний: 500$, відсоткова ставка: 3%\n\n"
                            + "Оберіть ім’я клієнта та натисніть кнопку 'Показати'.");
                }
            }
        });

        // Обробка кнопки "Звіт"
        generateSummaryBtn.addActionListener(event ->
                JOptionPane.showMessageDialog(this,
                        "Звіт по клієнтах:\n"
                                + "1. Іван Петренко – 2 рахунки\n"
                                + "2. Олена Коваль – 1 рахунок\n"
                                + "3. Михайло Сидоренко – 1 рахунок",
                        "Звіт",
                        JOptionPane.INFORMATION_MESSAGE)
        );

        // Обробка кнопки "Про програму"
        appInfoBtn.addActionListener(event ->
                JOptionPane.showMessageDialog(this,
                        "Прототип банківської системи.\n© 2026 MyBank Demo",
                        "Про програму",
                        JOptionPane.INFORMATION_MESSAGE)
        );

        // Налаштування вікна
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] mainArgs) {
        SwingUtilities.invokeLater(ClientDashboardFrame::new);
    }
}