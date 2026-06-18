/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.List;

public class FinanceManager {
    private static final List<ClientProfile> clientRoster = new ArrayList<>();

    private FinanceManager() {}

    public static void resetData() { clientRoster.clear(); }

    public static void registerClient(ClientProfile clientObj) { clientRoster.add(clientObj); }

    public static ClientProfile registerOrRetrieveClient(String fName, String lName) {
        for (ClientProfile clientObj : clientRoster) {
            if (clientObj.fetchGivenName().equalsIgnoreCase(fName) && clientObj.fetchSurname().equalsIgnoreCase(lName)) {
                return clientObj;
            }
        }
        ClientProfile clientObj = new ClientProfile(fName, lName);
        clientRoster.add(clientObj);
        return clientObj;
    }

    public static ClientProfile fetchClientAt(int position) {
        if (position < 0 || position >= clientRoster.size()) return null;
        return clientRoster.get(position);
    }

    public static int countTotalClients() { return clientRoster.size(); }

    public static List<ClientProfile> fetchAllClients() { return clientRoster; }
}