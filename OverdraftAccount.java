/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
public class OverdraftAccount extends AccountStatement {
    private double maxOverdraft; // allowed overdraft amount

    public OverdraftAccount(double initialBalance) {
        this(initialBalance, 0.0);
    }

    public OverdraftAccount(double initialBalance, double creditLimit) {
        super(initialBalance);
        this.maxOverdraft = creditLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (currentBalance + maxOverdraft >= amount) {
            currentBalance -= amount;
            return true;
        }
        return false;
    }

    public double getOverdraftLimit() { return maxOverdraft; }

    @Override
    public String getAccountType() { return "Checking"; }

    @Override
    public String toString() {
        return String.format("%s: $%.2f, overdraft: $%.2f", getAccountType(), currentBalance, maxOverdraft);
    }
}