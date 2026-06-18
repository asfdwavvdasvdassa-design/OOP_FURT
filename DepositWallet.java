/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
public class DepositWallet extends AccountStatement {
    private double percentYield; // percent

    public DepositWallet(double initialFunds, double percentYield) {
        super(initialFunds);
        this.percentYield = percentYield;
    }

    @Override
    public boolean withdraw(double cashSum) {
        if (cashSum <= 0) return false;
        if (currentBalance >= cashSum) {
            currentBalance -= cashSum;
            return true;
        }
        return false;
    }

    public double getPercentYield() { return percentYield; }

    @Override
    public String getAccountType() { return "Savings"; }

    @Override
    public String toString() {
        return String.format("%s: $%.2f, interest rate: %.2f%%", getAccountType(), currentBalance, percentYield);
    }
}