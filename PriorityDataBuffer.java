/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prioritystructure;

/**
 *
 * @author user
 */
public class PriorityDataBuffer {
    private int limitSize;
    private long[] internalBuffer;
    private int sizeCounter;

    public PriorityDataBuffer(int allocatedSize) {
        limitSize = allocatedSize;
        internalBuffer = new long[limitSize];
        sizeCounter = 0;
    }

    public void insertItem(long inputData) {
        int i;
        if (sizeCounter == 0) {
            internalBuffer[sizeCounter++] = inputData;
        } else {
            for (i = sizeCounter - 1; i >= 0; i--) {
                if (inputData > internalBuffer[i])
                    internalBuffer[i + 1] = internalBuffer[i];
                else
                    break;
            }
            internalBuffer[i + 1] = inputData;
            sizeCounter++;
        }
    }

    public long removeItem() {
        return internalBuffer[--sizeCounter];
    }

    public long peekMinItem() {
        return internalBuffer[sizeCounter - 1];
    }

    public boolean isBufferEmpty() {
        return (sizeCounter == 0);
    }

    public boolean isBufferFull() {
        return (sizeCounter == limitSize);
    }
}