/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.textparser;

/**
 *
 * @author user
 */
class StringInverter {
    private String originalString;

    public StringInverter(String sourceText) {
        originalString = sourceText;
    }

    public String executeReversal() {
        int capacityNeeded = originalString.length();
        TextStack charStack = new TextStack(capacityNeeded);

        for (int index = 0; index < originalString.length(); index++) {
            char currentSymbol = originalString.charAt(index);
            charStack.addChar(currentSymbol);
        }

        String reversedResult = "";
        while (!charStack.isStackEmpty()) {
            char currentSymbol = charStack.removeChar();
            reversedResult += currentSymbol;
        }
        return reversedResult;
    }
}