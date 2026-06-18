/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.textparser;

/**
 *
 * @author user
 */
class TextStack {
    private int capacityLimit;
    private char[] characterStorage;
    private int topPointer;

    public TextStack(int maxCapacity) {
        capacityLimit = maxCapacity;
        characterStorage = new char[capacityLimit];
        topPointer = -1;
    }

    public void addChar(char newSymbol) {
        characterStorage[++topPointer] = newSymbol;
    }

    public char removeChar() {
        return characterStorage[topPointer--];
    }

    public boolean isStackEmpty() {
        return (topPointer == -1);
    }
}