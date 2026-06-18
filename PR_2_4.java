package com.mycompany.pr_2_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PR_2_4 extends JFrame {
    private JComboBox<String> comboClients;
    private JTextArea textArea;
    private JButton btnShow, btnReport, btnAbout;

    public PR_2_4() {
        super("Клієнти MyBank");

        // Список клієнтів
        comboClients = new JComboBox<>(new String[]{"Іван Петренко"});

        // Кнопки
        btnShow = new JButton("Показати");
        btnReport = new JButton("Звіт");
        btnAbout = new JButton("Про програму");

        // Текстове поле
        textArea = new JTextArea(10, 30);
        textArea.setEditable(false);

        // Панель для кнопок
        JPanel panelButtons = new JPanel();
        panelButtons.add(btnShow);
        panelButtons.add(btnReport);
        panelButtons.add(btnAbout);

        // Додавання елементів у вікно
        setLayout(new BorderLayout());
        add(comboClients, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        add(panelButtons, BorderLayout.SOUTH);

        // Обробка натискання кнопки "Показати"
        btnShow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String client = (String) comboClients.getSelectedItem();
                if ("Іван Петренко".equals(client)) {
                    textArea.setText("Іван Петренко, клієнт #1\n"
                            + "------------------------------\n"
                            + "Рахунки:\n"
                            + "#0 - Поточний: 1500$, овердрафт: 200$\n"
                            + "#1 - Заощаджувальний: 1000$, відсоткова ставка: 5%\n\n"
                            + "Оберіть ім’я клієнта та натисніть кнопку 'Показати'.");
                }
            }
        });

        // Обробка кнопки "Звіт"
        btnReport.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Функція створення звіту ще не реалізована.")
        );

        // Обробка кнопки "Про програму"
        btnAbout.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Прототип банківської системи.\nРозроблено для демонстрації.")
        );

        // Налаштування вікна
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(PR_2_4::new);
    }
}
