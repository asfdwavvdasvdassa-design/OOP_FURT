/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankapp1;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankTerminalManager {

    // Простий клас для зберігання клієнтів банку
    static class ClientProfile {
        String fullName;
        double financialBalance;

        ClientProfile(String fullName, double financialBalance) {
            this.fullName = fullName;
            this.financialBalance = financialBalance;
        }

        @Override
        public String toString() {
            return fullName + " — баланс: " + financialBalance + " грн";
        }
    }

    private static final List<ClientProfile> databaseRecords = new ArrayList<>();

    public static void main(String[] mainArgs) {
        Scanner keyboardInput = new Scanner(System.in);

        // Початкові дані
        databaseRecords.add(new ClientProfile("Іван Іванов", 5000));
        databaseRecords.add(new ClientProfile("Марія Петренко", 12300));
        databaseRecords.add(new ClientProfile("Олег Коваль", 7850));

        System.out.println("=== Банківська система CLI ===");
        System.out.println("Введіть 'help' для списку команд.");

        while (true) {
            System.out.print("bank> ");
            String parsedInstruction = keyboardInput.nextLine().trim().toLowerCase();

            if (parsedInstruction.equals("exit") || parsedInstruction.equals("e")) {
                System.out.println("Вихід із програми...");
                break;

            } else if (parsedInstruction.equals("help") || parsedInstruction.equals("h")) {
                System.out.println("""
                        Доступні команди:
                        help (h)    — показати цю довідку
                        list (l)    — список клієнтів
                        info <n>    — показати інформацію про клієнта №n
                        add         — додати нового клієнта
                        report (r)  — створити звіт по клієнтах
                        exit (e)    — вийти
                        """);

            } else if (parsedInstruction.equals("list") || parsedInstruction.equals("l")) {
                for (int indexCounter = 0; indexCounter < databaseRecords.size(); indexCounter++) {
                    System.out.println((indexCounter + 1) + ". " + databaseRecords.get(indexCounter).fullName);
                }

            } else if (parsedInstruction.startsWith("info")) {
                String[] segments = parsedInstruction.split(" ");
                if (segments.length < 2) {
                    System.out.println("❌ Вкажіть номер клієнта (наприклад: info 1)");
                } else {
                    try {
                        int elementOffset = Integer.parseInt(segments[1]) - 1;
                        if (elementOffset >= 0 && elementOffset < databaseRecords.size()) {
                            System.out.println(databaseRecords.get(elementOffset));
                        } else {
                            System.out.println("❌ Клієнта з таким номером не існує.");
                        }
                    } catch (NumberFormatException errorException) {
                        System.out.println("❌ Некоректний номер.");
                    }
                }

            } else if (parsedInstruction.equals("add")) {
                System.out.print("Введіть ім'я клієнта: ");
                String capturedName = keyboardInput.nextLine();
                System.out.print("Початковий баланс: ");
                double capturedBalance = keyboardInput.nextDouble();
                keyboardInput.nextLine(); // очищає буфер
                databaseRecords.add(new ClientProfile(capturedName, capturedBalance));
                System.out.println("✅ Клієнта додано.");

            } else if (parsedInstruction.equals("report") || parsedInstruction.equals("r")) {
                System.out.println("--- Звіт по клієнтах ---");
                for (ClientProfile mappedProfile : databaseRecords) {
                    System.out.println(mappedProfile);
                }
                System.out.println("-------------------------");

            } else {
                System.out.println("❓ Невідома команда. Введіть 'help' для довідки.");
            }
        }

        keyboardInput.close();
    }
}