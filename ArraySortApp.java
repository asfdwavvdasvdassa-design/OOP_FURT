/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sortalgorithms;

/**
 *
 * @author user
 */
public class ArraySortApp {
    public static void main(String[] args) {
        DataRegistry dataCollection = new DataRegistry(20);
        dataCollection.fillWithRandomValues(10, 100); // 10 випадкових чисел до 100

        System.out.println("Масив до сортування:");
        dataCollection.printElements();

        dataCollection.executeBubbleSort();

        System.out.println("Масив після сортування бульбашкою:");
        dataCollection.printElements();
    }
}