/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mathoperations;

/**
 *
 * @author user
 */
import java.io.*;

public class CalculatorService {

    // Метод для зчитування рядка
    public static String getStringInput() throws IOException {
        BufferedReader consoleReader = new BufferedReader(new InputStreamReader(System.in));
        return consoleReader.readLine();
    }

    // Метод для зчитування дійсного числа
    public static float getFloatNumber() throws IOException {
        while (true) {
            try {
                String lineText = getStringInput();
                return Float.parseFloat(lineText);
            } catch (NumberFormatException nfe) {
                System.out.println("Помилка! Введіть дійсне число:");
            }
        }
    }

    // Метод для зчитування цілого числа
    public static int getIntNumber() throws IOException {
        while (true) {
            try {
                String lineText = getStringInput();
                return Integer.parseInt(lineText);
            } catch (NumberFormatException nfe) {
                System.out.println("Помилка! Введіть ціле число:");
            }
        }
    }

    // Метод порівняння двох чисел
    public static void compareTwoValues(float numA, float numB) {
        if (numA > numB)
            System.out.println(numA + " більше за " + numB);
        else if (numA < numB)
            System.out.println(numA + " менше за " + numB);
        else
            System.out.println("Числа рівні");
    }

    // Арифметичні методи
    public static float addValues(float variableX, float variableY) {
        return variableX + variableY;
    }

    public static float subtractValues(float variableX, float variableY) {
        return variableX - variableY;
    }

    public static float multiplyValues(float variableX, float variableY) {
        return variableX * variableY;
    }

    public static float divideValues(float variableX, float variableY) {
        if (variableY == 0) {
            System.out.println("Ділення на нуль неможливе!");
            return 0;
        }
        return variableX / variableY;
    }

    // Метод збільшення суми і різниці у циклі
    public static void runLoopCalculation(int baseA, int baseB) {
        int calculatedSum = baseA + baseB;
        int calculatedDiff = baseA - baseB;
        for (int i = 1; i <= 10; i++) {
            System.out.println("Ітерація " + i + ": сума = " + (calculatedSum * i * 10) + ", різниця = " + (calculatedDiff * i * 5));
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Введіть перше число:");
        float firstNumber = getFloatNumber();

        System.out.println("Введіть друге число:");
        float secondNumber = getFloatNumber();

        System.out.println("\nПорівняння чисел:");
        compareTwoValues(firstNumber, secondNumber);

        System.out.println("\nСума = " + addValues(firstNumber, secondNumber));
        System.out.println("Різниця = " + subtractValues(firstNumber, secondNumber));
        System.out.println("Множення = " + multiplyValues(firstNumber, secondNumber));
        System.out.println("Ділення = " + divideValues(firstNumber, secondNumber));

        System.out.println("\nТестуємо цикл збільшення суми та різниці:");
        runLoopCalculation((int) firstNumber, (int) secondNumber);
    }
}