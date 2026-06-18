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

public class DataArrayManager {
    private long[] dataStorage;
    private int elementCount;

    public DataArrayManager(int maxCapacity) {
        dataStorage = new long[maxCapacity];
        elementCount = 0;
    }

    public void addValue(long newValue) {
        dataStorage[elementCount] = newValue;
        elementCount++;
    }

    public void fillWithRandomNumbers(int amount, int limit) {
        Random randomGenerator = new Random();
        for (int index = 0; index < amount; index++) {
            addValue(randomGenerator.nextInt(limit));
        }
    }

    public void printElements() {
        for (int idx = 0; idx < elementCount; idx++)
            System.out.print(dataStorage[idx] + " ");
        System.out.println();
    }

    public void performBubbleSort() {
        for (int outerLoopIdx = elementCount - 1; outerLoopIdx > 1; outerLoopIdx--) {
            for (int innerLoopIdx = 0; innerLoopIdx < outerLoopIdx; innerLoopIdx++) {
                if (dataStorage[innerLoopIdx] > dataStorage[innerLoopIdx + 1]) {
                    long swapTemp = dataStorage[innerLoopIdx];
                    dataStorage[innerLoopIdx] = dataStorage[innerLoopIdx + 1];
                    dataStorage[innerLoopIdx + 1] = swapTemp;
                }
            }
        }
    }
}