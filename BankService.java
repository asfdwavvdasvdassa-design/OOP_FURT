/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tuidemo;

/**
 *
 * @author user
 */
public class BankService {
    private AccountHolder[] members;

    public BankService() {
        members = new AccountHolder[2];
        members[0] = new AccountHolder("Іван Іваненко", 1500.0);
        members[1] = new AccountHolder("Олена Петренко", 2300.0);
    }

    public AccountHolder getMember(int index) {
        if (index >= 0 && index < members.length) {
            return members[index];
        } else {
            return null;
        }
    }

    public int getMemberCount() {
        return members.length;
    }
}