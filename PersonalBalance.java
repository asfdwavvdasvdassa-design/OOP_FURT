/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuidemo;

/**
 *
 * @author user
 */
public class PersonalBalance {
    private double availableCash;

    public PersonalBalance(double openingBalance) {
        this.availableCash = openingBalance;
    }

    public double getAvailableCash() {
        return availableCash;
    }

    public void deposit(double amount) {
        availableCash += amount;
    }

    public void withdraw(double amount) {
        if (amount <= availableCash) {
            availableCash -= amount;
        }
    }
}