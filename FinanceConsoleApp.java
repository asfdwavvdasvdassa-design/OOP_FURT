/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.banking_platform;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FinanceConsoleApp {

    static class WalletData {
        private double walletBalance;

        public WalletData(double baseAmount) {
            this.walletBalance = baseAmount;
        }

        public double readBalance() {
            return walletBalance;
        }

        public void putMoney(double sumValue) {
            if (sumValue > 0) {
                walletBalance += sumValue;
                System.out.println("✅ Зараховано " + sumValue + " грн.");
            } else {
                System.out.println("❌ Невірна сума!");
            }
        }

        public void takeMoney(double sumValue) {
            if (sumValue > 0 && sumValue <= walletBalance) {
                walletBalance -= sumValue;
                System.out.println("💸 Знято " + sumValue + " грн.");
            } else {
                System.out.println("❌ Недостатньо коштів або невірна сума!");
            }
        }
    }

    static class ClientProfile {
        private String clientName;
        private List<WalletData> clientWallets = new ArrayList<>();

        public ClientProfile(String clientName, double baseAmount) {
            this.clientName = clientName;
            clientWallets.add(new WalletData(baseAmount));
        }

        public String retrieveClientName() {
            return clientName;
        }

        public List<WalletData> retrieveWallets() {
            return clientWallets;
        }
    }

    static class BankAgency {
        private List<ClientProfile> clientsList = new ArrayList<>();

        public void addNewClient(String clientName, double baseAmount) {
            clientsList.add(new ClientProfile(clientName, baseAmount));
        }

        public List<ClientProfile> fetchAllClients() {
            return clientsList;
        }

        public ClientProfile findClientById(int positionIndex) {
            if (positionIndex >= 0 && positionIndex < clientsList.size()) {
                return clientsList.get(positionIndex);
            }
            return null;
        }
    }

    public static void main(String[] progArgs) {
        Scanner consoleReader = new Scanner(System.in);
        BankAgency centralAgency = new BankAgency();

        // Створюємо кількох клієнтів
        centralAgency.addNewClient("Іван Петренко", 1500);
        centralAgency.addNewClient("Олена Коваль", 2500);
        centralAgency.addNewClient("Марія Гнатюк", 800);

        System.out.println("💰 Ласкаво просимо до банківської системи!");
        System.out.println("Введіть 'help' для перегляду команд.\n");

        boolean isActiveLoop = true;
        while (isActiveLoop) {
            System.out.print("bank> ");
            String rawCommand = consoleReader.nextLine().trim();

            switch (rawCommand) {
                case "help":
                    System.out.println("""
                        📖 Доступні команди:
                        help         - показати це меню
                        list         - показати список клієнтів
                        info <id>    - показати інформацію про клієнта (0,1,2...)
                        deposit <id> <сума>  - зарахувати кошти на рахунок клієнта
                        withdraw <id> <сума> - зняти кошти з рахунку клієнта
                        report       - показати звіт про всіх клієнтів
                        exit         - вийти з програми
                        """);
                    break;

                case "list":
                    System.out.println("👥 Список клієнтів:");
                    int listIterator = 0;
                    for (ClientProfile clientObj : centralAgency.fetchAllClients()) {
                        System.out.println(listIterator + ": " + clientObj.retrieveClientName());
                        listIterator++;
                    }
                    break;

                case "report":
                    System.out.println("📊 Звіт по клієнтах банку:");
                    for (ClientProfile clientObj : centralAgency.fetchAllClients()) {
                        System.out.println("- " + clientObj.retrieveClientName() + ": "
                                + clientObj.retrieveWallets().get(0).readBalance() + " грн");
                    }
                    break;

                default:
                    if (rawCommand.startsWith("info")) {
                        try {
                            int clientId = Integer.parseInt(rawCommand.split(" ")[1]);
                            ClientProfile matchedClient = centralAgency.findClientById(clientId);
                            if (matchedClient != null) {
                                System.out.println("👤 Ім'я: " + matchedClient.retrieveClientName());
                                System.out.println("💰 Баланс: " + matchedClient.retrieveWallets().get(0).readBalance() + " грн");
                            } else {
                                System.out.println("❌ Клієнта з таким ID не знайдено!");
                            }
                        } catch (Exception parseError) {
                            System.out.println("❌ Використання: info <id>");
                        }
                    } else if (rawCommand.startsWith("deposit")) {
                        try {
                            String[] parsedTokens = rawCommand.split(" ");
                            int clientId = Integer.parseInt(parsedTokens[1]);
                            double sumValue = Double.parseDouble(parsedTokens[2]);
                            ClientProfile matchedClient = centralAgency.findClientById(clientId);
                            if (matchedClient != null) {
                                matchedClient.retrieveWallets().get(0).putMoney(sumValue);
                            } else {
                                System.out.println("❌ Клієнта не знайдено!");
                            }
                        } catch (Exception parseError) {
                            System.out.println("❌ Використання: deposit <id> <сума>");
                        }
                    } else if (rawCommand.startsWith("withdraw")) {
                        try {
                            String[] parsedTokens = rawCommand.split(" ");
                            int clientId = Integer.parseInt(parsedTokens[1]);
                            double sumValue = Double.parseDouble(parsedTokens[2]);
                            ClientProfile matchedClient = centralAgency.findClientById(clientId);
                            if (matchedClient != null) {
                                matchedClient.retrieveWallets().get(0).takeMoney(sumValue);
                            } else {
                                System.out.println("❌ Клієнта не знайдено!");
                            }
                        } catch (Exception parseError) {
                            System.out.println("❌ Використання: withdraw <id> <сума>");
                        }
                    } else if (rawCommand.equals("exit")) {
                        isActiveLoop = false;
                        System.out.println("👋 Дякуємо за використання банківської системи!");
                    } else {
                        System.out.println("❓ Невідома команда! Введіть 'help' для довідки.");
                    }
                    break;
            }
        }
    }
}