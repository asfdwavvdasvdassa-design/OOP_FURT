/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuidemo;

/**
 *
 * @author user
 */
public class AccountHolder {
    private String ownerName;
    private PersonalBalance safeStorage;

    public AccountHolder(String ownerName, double initialCash) {
        this.ownerName = ownerName;
        this.safeStorage = new PersonalBalance(initialCash);
    }

    public String getOwnerName() {
        return ownerName;
    }

    public PersonalBalance getSafeStorage() {
        return safeStorage;
    }
}