/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankGuiWindow extends JFrame {

    private final JComboBox<String> userSelectionBox;
    private final JComboBox<String> walletSelectionBox;
    private final JButton viewDetailsBtn;
    private final JButton generateDocBtn;
    private final JButton infoBtn;
    private final JButton addCashBtn;
    private final JButton takeCashBtn;
    private final JTextArea mainLogArea;
    private final JLabel footerStatusText;

    public BankGuiWindow() {
        super("MyBank Clients");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(560, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(6,6));
        setResizable(false);

        // Top panel: combo and buttons
        JPanel topContainer = new JPanel(new BorderLayout(6,6));
        JPanel selectorsRow = new JPanel();
        userSelectionBox = new JComboBox<>();
        walletSelectionBox = new JComboBox<>();
        walletSelectionBox.setPreferredSize(new Dimension(220, 26));
        userSelectionBox.setPreferredSize(new Dimension(220, 26));
        selectorsRow.add(userSelectionBox);
        selectorsRow.add(walletSelectionBox);

        JPanel actionButtonsGrid = new JPanel(new GridLayout(3,1,4,4));
        viewDetailsBtn = new JButton("Show");
        generateDocBtn = new JButton("Report");
        infoBtn = new JButton("About");
        actionButtonsGrid.add(viewDetailsBtn);
        actionButtonsGrid.add(generateDocBtn);
        actionButtonsGrid.add(infoBtn);

        topContainer.add(selectorsRow, BorderLayout.CENTER);
        topContainer.add(actionButtonsGrid, BorderLayout.EAST);

        add(topContainer, BorderLayout.NORTH);

        // center text area
        mainLogArea = new JTextArea();
        mainLogArea.setEditable(false);
        mainLogArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollContainer = new JScrollPane(mainLogArea);
        scrollContainer.setPreferredSize(new Dimension(520, 240));
        add(scrollContainer, BorderLayout.CENTER);

        // right-bottom deposit/withdraw small panel
        JPanel bottomContainer = new JPanel(new BorderLayout());
        JPanel operationalPanel = new JPanel();
        addCashBtn = new JButton("Deposit");
        takeCashBtn = new JButton("Withdraw");
        operationalPanel.add(addCashBtn);
        operationalPanel.add(takeCashBtn);
        bottomContainer.add(operationalPanel, BorderLayout.EAST);

        footerStatusText = new JLabel(" Choose a client name and press 'Show' button");
        footerStatusText.setBorder(BorderFactory.createEmptyBorder(4,6,4,6));
        bottomContainer.add(footerStatusText, BorderLayout.CENTER);

        add(bottomContainer, BorderLayout.SOUTH);

        // wire actions
        viewDetailsBtn.addActionListener(evt -> displaySelectedClient());
        generateDocBtn.addActionListener(evt -> triggerReportGeneration());
        infoBtn.addActionListener(evt -> showAppVersion());
        addCashBtn.addActionListener(evt -> processIncomingFunds());
        takeCashBtn.addActionListener(evt -> processOutgoingFunds());
        userSelectionBox.addActionListener(evt -> syncWalletsList());

        // load data and fill combos
        DataSource dataLoader = new DataSource("test.dat");
        dataLoader.loadData();
        rebuildUserCombo();
    }

    private void rebuildUserCombo() {
        userSelectionBox.removeAllItems();
        for (Customer clientObj : Bank.getCustomers()) {
            userSelectionBox.addItem(clientObj.getFirstName() + " " + clientObj.getLastName());
        }
        syncWalletsList();
    }

    private void syncWalletsList() {
        walletSelectionBox.removeAllItems();
        int chosenIdx = userSelectionBox.getSelectedIndex();
        if (chosenIdx >= 0) {
            Customer clientObj = Bank.getCustomer(chosenIdx);
            for (int i = 0; i < clientObj.getNumberOfAccounts(); i++) {
                Account accountObj = clientObj.getAccount(i);
                walletSelectionBox.addItem(String.format("#%d - %s", i, accountObj.toString()));
            }
        }
    }

    private void displaySelectedClient() {
        int chosenIdx = userSelectionBox.getSelectedIndex();
        if (chosenIdx < 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer.");
            return;
        }
        Customer clientObj = Bank.getCustomer(chosenIdx);
        StringBuilder htmlBuilder = new StringBuilder();
        htmlBuilder.append(String.format("<html><b>%s, customer #%d</b><br>---------------------------<br>",
                clientObj.getFirstName() + " " + clientObj.getLastName(), chosenIdx + 1));
        htmlBuilder.append("<pre>");
        htmlBuilder.append("Accounts:\n");
        for (int i = 0; i < clientObj.getNumberOfAccounts(); i++) {
            Account accountObj = clientObj.getAccount(i);
            htmlBuilder.append(String.format("#%d - %s\n", i, accountObj.toString()));
        }
        htmlBuilder.append("</pre></html>");

        StringBuilder plainTextBuilder = new StringBuilder();
        plainTextBuilder.append(clientObj.getFirstName()).append(" ").append(clientObj.getLastName()).append(", customer #").append(chosenIdx+1).append("\n");
        plainTextBuilder.append("---------------------------\n\n");
        plainTextBuilder.append("Accounts:\n");
        for (int i = 0; i < clientObj.getNumberOfAccounts(); i++) {
            Account accountObj = clientObj.getAccount(i);
            plainTextBuilder.append(String.format("#%d - %s\n", i, accountObj.toString()));
        }
        mainLogArea.setText(plainTextBuilder.toString());
        footerStatusText.setText("Showing information for " + clientObj.getFirstName() + " " + clientObj.getLastName());
        syncWalletsList();
    }

    private void triggerReportGeneration() {
        CustomerReport reporterInstance = new CustomerReport();
        String summaryText = reporterInstance.generateReport();
        mainLogArea.setText(summaryText);
        footerStatusText.setText("Report generated");
    }

    private void showAppVersion() {
        JOptionPane.showMessageDialog(this,
                "MyBank GUI Demo\nAuthor: your name\nVersion: 1.0",
                "About", JOptionPane.INFORMATION_MESSAGE);
    }

    private void processIncomingFunds() {
        int targetUserIdx = userSelectionBox.getSelectedIndex();
        int targetWalletIdx = walletSelectionBox.getSelectedIndex();
        if (targetUserIdx < 0 || targetWalletIdx < 0) {
            JOptionPane.showMessageDialog(this, "Select customer and account first.");
            return;
        }
        String inputVal = JOptionPane.showInputDialog(this, "Enter deposit amount:", "100");
        if (inputVal == null) return;
        try {
            double parsedAmount = Double.parseDouble(inputVal);
            Customer clientObj = Bank.getCustomer(targetUserIdx);
            Account accountObj = clientObj.getAccount(targetWalletIdx);
            if (accountObj.deposit(parsedAmount)) {
                displaySelectedClient();
                footerStatusText.setText(String.format("Deposited $%.2f to %s", parsedAmount, clientObj.toString()));
            } else {
                JOptionPane.showMessageDialog(this, "Deposit failed.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }

    private void processOutgoingFunds() {
        int targetUserIdx = userSelectionBox.getSelectedIndex();
        int targetWalletIdx = walletSelectionBox.getSelectedIndex();
        if (targetUserIdx < 0 || targetWalletIdx < 0) {
            JOptionPane.showMessageDialog(this, "Select customer and account first.");
            return;
        }
        String inputVal = JOptionPane.showInputDialog(this, "Enter withdraw amount:", "50");
        if (inputVal == null) return;
        try {
            double parsedAmount = Double.parseDouble(inputVal);
            Customer clientObj = Bank.getCustomer(targetUserIdx);
            Account accountObj = clientObj.getAccount(targetWalletIdx);
            if (accountObj.withdraw(parsedAmount)) {
                displaySelectedClient();
                footerStatusText.setText(String.format("Withdrew $%.2f from %s", parsedAmount, clientObj.toString()));
            } else {
                JOptionPane.showMessageDialog(this, "Insufficient funds or withdraw failed.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BankGuiWindow appFrame = new BankGuiWindow();
            appFrame.setVisible(true);
        });
    }
}