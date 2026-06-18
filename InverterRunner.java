/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.textparser;

/**
 *
 * @author user
 */
import java.io.*;

public class TextFlipperApp {
    public static void main(String[] args) throws IOException {
        String inputLine, flippedResult;
        while (true) {
            System.out.print("Введіть рядок: ");
            System.out.flush();
            inputLine = fetchLineFromConsole();
            if (inputLine.equals("")) break;

            WordReverser processingEngine = new WordReverser(inputLine);
            flippedResult = processingEngine.reverseStringData();
            System.out.println("Перевернутий рядок: " + flippedResult);
        }
    }

    public static String fetchLineFromConsole() throws IOException {
        InputStreamReader consoleStream = new InputStreamReader(System.in);
        BufferedReader dataBuffer = new BufferedReader(consoleStream);
        return dataBuffer.readLine();
    }
}