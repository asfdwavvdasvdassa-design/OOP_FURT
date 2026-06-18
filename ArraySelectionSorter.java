/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sortingutilities;

/**
 *
 * @author user
 */
import java.util.Random;

public class ArraySelectionSorter {
    private long[] storageItems;
    private int elementCount;

    public ArraySelectionSorter(int totalCapacity) {
        storageItems = new long[totalCapacity];
        elementCount = 0;
    }

    public void insertValue(long val) {
        storageItems[elementCount] = val;
        elementCount++;
    }

    public void fillWithRandomData(int count, int bound) {
        Random rand = new Random();
        for (int i = 0; i < count; i++) {
            insertValue(rand.nextInt(bound));
        }
    }

    public void displayElements() {
        for (int i = 0; i < elementCount; i++)
            System.out.print(storageItems[i] + " ");
        System.out.println();
    }

    public void executeSelectionSort() {
        for (int step = 0; step < elementCount - 1; step++) {
            int minIndex = step;
            for (int j = step + 1; j < elementCount; j++) {
                if (storageItems[j] < storageItems[minIndex]) {
                    minIndex = j;
                }
            }
            swapItems(step, minIndex);
        }
    }

    private void swapItems(int indexA, int indexB) {
        long tempBuffer = storageItems[indexA];
        storageItems[indexA] = storageItems[indexB];
        storageItems[indexB] = tempBuffer;
    }
}