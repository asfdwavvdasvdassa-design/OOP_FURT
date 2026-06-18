/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.reverse;

/**
 *
 * @author user
 */
import java.io.*;

public class ParenthesesValidator {
    public static void main(String[] args) throws IOException {
        String expressionLine;
        while (true) {
            System.out.print("Введіть вираз з дужками: ");
            System.out.flush();
            expressionLine = readConsoleString();
            if (expressionLine.equals("")) break;

            SyntaxFilter inspector = new SyntaxFilter(expressionLine);
            inspector.verifySyntax();
        }
    }

    public static String readConsoleString() throws IOException {
        InputStreamReader streamReader = new InputStreamReader(System.in);
        BufferedReader bufferReader = new BufferedReader(streamReader);
        return bufferReader.readLine();
    }
}