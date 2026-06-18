/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sortalgorithms;

public class SelectionSortRunner {
    public static void main(String[] args) {
        ArraySelectionSorter dataCollector = new ArraySelectionSorter(20);
        dataCollector.fillWithRandomData(10, 100); // 10 випадкових чисел до 100

        System.out.println("Масив до сортування:");
        dataCollector.displayElements();

        dataCollector.executeSelectionSort();

        System.out.println("Масив після сортування вибором:");
        dataCollector.displayElements();
    }
}