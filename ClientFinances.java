/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuldem1;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Клас Рахунок
class ClientFinances {
    private double assetVolume;

    public ClientFinances(double assetVolume) {
        this.assetVolume = assetVolume;
    }

    public double getAssetVolume() {
        return assetVolume;
    }

    public void topUp(double cashValue) {
        assetVolume += cashValue;
    }

    public void deduct(double cashValue) {
        if (cashValue <= assetVolume) {
            assetVolume -= cashValue;
        } else {
            System.out.println("Недостатньо коштів!");
        }
    }
}

// Клас Клієнт
class RegisteredUser {
    private String nameString;
    private String surnameString;
    private List<ClientFinances> accountsHoldings = new ArrayList<>();

    public RegisteredUser(String nameString, String surnameString) {
        this.nameString = nameString;
        this.surnameString = surnameString;
    }

    public void attachAccount(ClientFinances financeObj) {
        accountsHoldings.add(financeObj);
    }

    public String getNameString() {
        return nameString;
    }

    public String getSurnameString() {
        return surnameString;
    }

    public int getAccountsHoldingsSize() {
        return accountsHoldings.size();
    }

    public ClientFinances fetchHoldingByIndex(int targetIdx) {
        return accountsHoldings.get(targetIdx);
    }

    public List<ClientFinances> getAccountsHoldings() {
        return accountsHoldings;
    }
}

// Клас Банк
class DatabaseManager {
    private List<RegisteredUser> recordsCollection = new ArrayList<>();

    public void storeUser(RegisteredUser userInstance) {
        recordsCollection.add(userInstance);
    }

    public int getRecordsCollectionSize() {
        return recordsCollection.size();
    }

    public RegisteredUser findUserByIndex(int targetIdx) {
        if (targetIdx >= 0 && targetIdx < recordsCollection.size()) {
            return recordsCollection.get(targetIdx);
        }
        return null;
    }

    public List<RegisteredUser> fetchRecordsCollection() {
        return recordsCollection;
    }
}

// Головний клас CLI
public class MainInteractiveShell {

    private static DatabaseManager centralDatabase = new DatabaseManager();

    public static void main(String[] mainArgs) {
        populateInitialDatabase();
        Scanner textScanner = new Scanner(System.in);
        System.out.println("Вітаємо у банківському CLI!");
        System.out.println("Введіть 'help' щоб переглянути доступні команди.");

        while (true) {
            System.out.print("\nbank> ");
            String incomingString = textScanner.nextLine().trim();

            if (incomingString.equalsIgnoreCase("exit") || incomingString.equalsIgnoreCase("e")) {
                System.out.println("До побачення!");
                break;
            } else if (incomingString.equalsIgnoreCase("help") || incomingString.equalsIgnoreCase("h")) {
                renderMenuGuide();
            } else if (incomingString.equalsIgnoreCase("customers") || incomingString.equalsIgnoreCase("cus")) {
                outputUsersList();
            } else if (incomingString.startsWith("select")) {
                processSingleUserView(incomingString);
            } else if (incomingString.equalsIgnoreCase("report")) {
                runSummaryAudit();
            } else {
                System.out.println("Невідома команда. Напишіть 'help' для списку команд.");
            }
        }

        textScanner.close();
    }

    // Ініціалізація даних (імітація завантаження з файлу)
    private static void populateInitialDatabase() {
        RegisteredUser person1 = new RegisteredUser("Іван", "Іваненко");
        person1.attachAccount(new ClientFinances(1200.50));
        person1.attachAccount(new ClientFinances(5000.00));

        RegisteredUser person2 = new RegisteredUser("Марія", "Петренко");
        person2.attachAccount(new ClientFinances(300.00));

        RegisteredUser person3 = new RegisteredUser("Олег", "Коваленко");
        person3.attachAccount(new ClientFinances(15000.00));
        person3.attachAccount(new ClientFinances(700.00));

        centralDatabase.storeUser(person1);
        centralDatabase.storeUser(person2);
        centralDatabase.storeUser(person3);
    }

    private static void renderMenuGuide() {
        System.out.println("\nДоступні команди:");
        System.out.println("help або h       - показати цю довідку");
        System.out.println("customers або cus - список клієнтів");
        System.out.println("select <id>      - показати інформацію про клієнта");
        System.out.println("report           - повний звіт по всіх клієнтах");
        System.out.println("exit або e       - вихід з програми");
    }

    private static void outputUsersList() {
        System.out.println("\nСписок клієнтів банку:");
        int serialNumber = 1;
        for (RegisteredUser profile : centralDatabase.fetchRecordsCollection()) {
            System.out.println(serialNumber + ". " + profile.getNameString() + " " + profile.getSurnameString());
            serialNumber++;
        }
    }

    private static void processSingleUserView(String commandToken) {
        try {
            String[] segments = commandToken.split(" ");
            int positionOffset = Integer.parseInt(segments[1]) - 1;
            RegisteredUser profile = centralDatabase.findUserByIndex(positionOffset);
            if (profile == null) {
                System.out.println("❌ Невірний номер клієнта!");
            } else {
                System.out.println("\nІнформація про клієнта:");
                System.out.println("Ім'я: " + profile.getNameString() + " " + profile.getSurnameString());
                int innerSerialNumber = 1;
                for (ClientFinances holding : profile.getAccountsHoldings()) {
                    System.out.println("  Рахунок " + innerSerialNumber + ": баланс = " + holding.getAssetVolume());
                    innerSerialNumber++;
                }
            }
        } catch (Exception runtimeEx) {
            System.out.println("❌ Невірний формат. Приклад: select 1");
        }
    }

    private static void runSummaryAudit() {
        System.out.println("\n=== Звіт по клієнтах банку ===");
        int outerSerialNumber = 1;
        for (RegisteredUser profile : centralDatabase.fetchRecordsCollection()) {
            System.out.println(outerSerialNumber + ". " + profile.getNameString() + " " + profile.getSurnameString());
            int innerSerialNumber = 1;
            for (ClientFinances holding : profile.getAccountsHoldings()) {
                System.out.println("   Рахунок " + innerSerialNumber + ": баланс = " + holding.getAssetVolume());
                innerSerialNumber++;
            }
            outerSerialNumber++;
        }
    }
}