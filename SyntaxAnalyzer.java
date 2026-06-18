/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.textparser;

/**
 *
 * @author user
 */
class SyntaxAnalyzer {
    private String rawData;

    public SyntaxAnalyzer(String dataIn) {
        rawData = dataIn;
    }

    public void performAnalysis() {
        TextStack symbolStack = new TextStack(rawData.length());

        for (int index = 0; index < rawData.length(); index++) {
            char currentSymbol = rawData.charAt(index);

            switch (currentSymbol) {
                case '{':
                case '[':
                case '(':
                    symbolStack.addChar(currentSymbol);
                    break;

                case '}':
                case ']':
                case ')':
                    if (!symbolStack.isStackEmpty()) {
                        char extractedChar = symbolStack.removeChar();
                        if ((currentSymbol == '}' && extractedChar != '{') ||
                                (currentSymbol == ']' && extractedChar != '[') ||
                                (currentSymbol == ')' && extractedChar != '(')) {
                            System.out.println("Помилка: " + currentSymbol + " на позиції " + index);
                        }
                    } else {
                        System.out.println("Помилка: " + currentSymbol + " на позиції " + index);
                    }
                    break;
            }
        }

        if (!symbolStack.isStackEmpty()) {
            System.out.println("Помилка: незакриті дужки");
        } else {
            System.out.println("Дужки розставлені правильно");
        }
    }
}