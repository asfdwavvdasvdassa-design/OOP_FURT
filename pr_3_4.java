package com.mycompany.pr_2_4;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class pr_3_4 extends JFrame {
    private JComboBox<String> comboClients;
    private JTextArea textArea;
    private JButton btnShow, btnAbout;

    public pr_3_4() {
        super("Клієнти MyBank");

        // Список клієнтів
        comboClients = new JComboBox<>(new String[]{
                "Іван Петренко",
                "Олена Коваль",
                "Михайло Сидоренко"
        });

        // Кнопки
        btnShow = new JButton("Показати");
        btnAbout = new JButton("?");

        // Текстове поле
        textArea = new JTextArea(10, 30);
        textArea.setEditable(false);
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));

        // Панель для верхньої частини (список + кнопки)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(comboClients);
        topPanel.add(btnShow);
        topPanel.add(btnAbout);

        // Додавання елементів у вікно
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Обробка кнопки "Показати"
        btnShow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String client = (String) comboClients.getSelectedItem();
                if ("Іван Петренко".equals(client)) {
                    textArea.setText("Іван Петренко\n"
                            + "Рахунок: #0\n"
                            + "Тип рахунку: Заощаджувальний\n"
                            + "Баланс: $100.0");
                } else if ("Олена Коваль".equals(client)) {
                    textArea.setText("Олена Коваль\n"
                            + "Рахунок: #0\n"
                            + "Тип рахунку: Поточний\n"
                            + "Баланс: $2000.0");
                } else if ("Михайло Сидоренко".equals(client)) {
                    textArea.setText("Михайло Сидоренко\n"
                            + "Рахунок: #0\n"
                            + "Тип рахунку: Поточний\n"
                            + "Баланс: $1060.0");
                }
            }
        });

        // Обробка кнопки "?"
        btnAbout.addActionListener(e ->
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(pr_3_4::new);
    }
}
