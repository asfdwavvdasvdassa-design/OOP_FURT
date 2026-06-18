/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
public class ClientSummaryReport {
    public String createSummary() {
        StringBuilder reportBuilder = new StringBuilder();
        reportBuilder.append("CUSTOMERS REPORT\n");
        reportBuilder.append("===============================\n");
        for (int clientIdx = 0; clientIdx < FinanceManager.countTotalClients(); clientIdx++) {
            ClientProfile clientObj = FinanceManager.fetchClientAt(clientIdx);
            reportBuilder.append(String.format("%d) %s\n", clientIdx + 1, clientObj.toString()));
            for (int recordIdx = 0; recordIdx < clientObj.countTotalRecords(); recordIdx++) {
                FinancialRecord recordObj = clientObj.fetchRecord(recordIdx);
                reportBuilder.append(String.format("    #%d - %s\n", recordIdx, recordObj.toString()));
            }
            reportBuilder.append("\n");
        }
        return reportBuilder.toString();
    }
}