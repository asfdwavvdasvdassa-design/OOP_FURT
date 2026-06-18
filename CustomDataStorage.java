/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.lowarrayproject;

/**
 *
 * @author user
 */
class CustomDataStorage {

    private long[] storageItems;

    public CustomDataStorage(int maxCapacity) {
        storageItems = new long[maxCapacity];
    }

    public void setValue(int index, long newValue) {
        storageItems[index] = newValue;
    }

    public long getValue(int index) {
        return storageItems[index];
    }

    public void shiftElementsLeft(int startIndex, int currentSize) {
        for (int i = startIndex; i < currentSize - 1; i++) {
            storageItems[i] = storageItems[i + 1];
        }
    }

    public int countOccurrences(long targetElement, int currentSize) {
        int occurrences = 0;
        for (int i = 0; i < currentSize; i++) {
            if (storageItems[i] == targetElement) {
                occurrences++;
            }
        }
        return occurrences;
    }
}