

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matissedemo;

/**
 *
 * @author user
 */
public abstract class FinancialRecord {
    protected double totalFunds;

    public FinancialRecord(double startAmount) {
        this.totalFunds = startAmount;
    }

    public double fetchTotalFunds() { return totalFunds; }

    public boolean putMoney(double sum) {
        if (sum <= 0) return false;
        totalFunds += sum;
        return true;
    }

    public abstract boolean takeMoney(double sum);

    public abstract String obtainRecordCategory();

    @Override
    public String toString() {
        return String.format("%s: $%.2f", obtainRecordCategory(), fetchTotalFunds());
    }
}

