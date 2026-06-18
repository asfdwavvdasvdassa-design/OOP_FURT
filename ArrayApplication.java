/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.lowarrayproject;

/**
 *
 * @author user
 */
public class ArrayApplication {
    public static void main(String[] args) {
        CustomDataStorage storageObject = new CustomDataStorage(100);
        int totalItems = 10;

        long[] baseArray = {87, 45, 75, 63, 45, 99, 45, 23, 45, 12};
        for (int i = 0; i < totalItems; i++) {
            storageObject.setValue(i, baseArray[i]);
        }

        System.out.print("Масив: ");
        for (int i = 0; i < totalItems; i++) {
            System.out.print(storageObject.getValue(i) + " ");
        }
        System.out.println();

        long searchNum = 45;
        int totalFound = storageObject.countOccurrences(searchNum, totalItems);
        System.out.println("Кількість елементів, рівних " + searchNum + ": " + totalFound);

        for (int i = 0; i < totalItems; i++) {
            if (storageObject.getValue(i) == searchNum) {
                storageObject.shiftElementsLeft(i, totalItems);
                totalItems--;
                break;
            }
        }

        System.out.print("Масив після видалення першого " + searchNum + ": ");
        for (int i = 0; i < totalItems; i++) {
            System.out.print(storageObject.getValue(i) + " ");
        }
        System.out.println();
    }
}