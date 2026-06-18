/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
import java.io.*;
import java.util.*;

public class DataImporter {
    private final String targetFileName;

    public DataImporter(String targetFileName) {
        this.targetFileName = targetFileName;
    }

    public void fetchDataFromFile() {
        FinanceManager.resetData();
        File fileObj = new File(targetFileName);
        if (!fileObj.exists()) {
            System.out.println("Data file not found: " + targetFileName + "  — using default sample data.");
            injectSampleInformation();
            return;
        }
        try (BufferedReader readerStream = new BufferedReader(new FileReader(fileObj))) {
            String textLine;
            while ((textLine = readerStream.readLine()) != null) {
                textLine = textLine.trim();
                if (textLine.isEmpty() || textLine.startsWith("#")) continue;
                // expected: First,Last,Type,Balance,Extra?
                String[] dataTokens = textLine.split(",");
                if (dataTokens.length < 4) continue;
                String firstNameToken = dataTokens[0].trim();
                String lastNameToken = dataTokens[1].trim();
                String recordType = dataTokens[2].trim();
                double initialFunds = Double.parseDouble(dataTokens[3].trim());
                ClientProfile clientEntity = FinanceManager.registerOrRetrieveClient(firstNameToken, lastNameToken);
                if (recordType.equalsIgnoreCase("C")) {
                    double overdraftLimit = 0.0;
                    if (dataTokens.length >= 5) {
                        try { overdraftLimit = Double.parseDouble(dataTokens[4].trim()); } catch (Exception parseErr) {}
                    }
                    clientEntity.appendRecord(new ActiveFinancialRecord(initialFunds, overdraftLimit));
                } else { // assume Savings
                    double interestRate = 0.0;
                    if (dataTokens.length >= 5) {
                        try { interestRate = Double.parseDouble(dataTokens[4].trim()); } catch (Exception parseErr) {}
                    }
                    clientEntity.appendRecord(new PassiveFinancialRecord(initialFunds, interestRate));
                }
            }
            System.out.println("Loaded data from " + targetFileName + " (" + FinanceManager.countTotalClients() + " customers).");
        } catch (IOException ioErr) {
            ioErr.printStackTrace();
            injectSampleInformation();
        }
    }

    private void injectSampleInformation() {
        // fallback sample
        ClientProfile client1 = FinanceManager.registerOrRetrieveClient("John", "Doe");
        client1.appendRecord(new ActiveFinancialRecord(1500, 200));
        client1.appendRecord(new PassiveFinancialRecord(1000, 5));

        ClientProfile client2 = FinanceManager.registerOrRetrieveClient("Jane", "Smith");
        client2.appendRecord(new ActiveFinancialRecord(800, 100));

        ClientProfile client3 = FinanceManager.registerOrRetrieveClient("Bob", "Brown");
        client3.appendRecord(new PassiveFinancialRecord(1200, 3));
    }
}