/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pr_8;

/**
 *
 * @author user
 */
public class HashRunner {
    public static void main(String[] args) {
        int tableCapacity = 10;
        int randomCount = 5;
        int rangeMultiplier = 10;

        System.out.println("Створення хеш-таблиці розміром " + tableCapacity);
        CustomHashTable mainHashTable = new CustomHashTable(tableCapacity);

        // Автоматичне заповнення випадковими значеннями
        System.out.println("Автоматичне заповнення " + randomCount + " випадковими елементами:");
        for (int i = 0; i < randomCount; i++) {
            int randomKey = (int)(Math.random() * rangeMultiplier * tableCapacity);
            System.out.println("  Вставка: " + randomKey);
            mainHashTable.putElement(new StorageRecord(randomKey));
        }

        // Ручна вставка (автоматично)
        int[] fixedKeys = {23, 45, 67, 89};
        System.out.println("Ручна вставка ключів: 23, 45, 67, 89");
        for (int currentKey : fixedKeys) {
            System.out.println("  Вставка: " + currentKey);
            mainHashTable.putElement(new StorageRecord(currentKey));
        }

        // Показ таблиці
        System.out.println("\nПоточна таблиця:");
        mainHashTable.printTableStructure();
        System.out.println("Середній розмір групи: " + mainHashTable.computeAverageClusterSize());

        // Пошук
        int targetKey = 67;
        System.out.println("\nПошук ключа: " + targetKey);
        StorageRecord matchedItem = mainHashTable.searchElement(targetKey);
        if (matchedItem != null)
            System.out.println("  Знайдено: " + targetKey);
        else
            System.out.println("  Не знайдено: " + targetKey);

        // Видалення
        int removalKey = 45;
        System.out.println("\nВидалення ключа: " + removalKey);
        mainHashTable.removeElement(removalKey);

        // Показ після видалення
        System.out.println("\nТаблиця після видалення:");
        mainHashTable.printTableStructure();
    }
}