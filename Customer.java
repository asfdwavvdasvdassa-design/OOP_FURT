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

public class Customer {
    private final String firstName;
    private final String lastName;
    private final List<AccountStatement> accountList = new ArrayList<>();

    public Customer(String firstName, String lastName) {
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    public void addAccount(AccountStatement statementObj) { accountList.add(statementObj); }

    public AccountStatement getAccount(int index) {
        if (index < 0 || index >= accountList.size()) return null;
        return accountList.get(index);
    }

    public int getNumberOfAccounts() { return accountList.size(); }

    public List<AccountStatement> getAccounts() { return accountList; }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}