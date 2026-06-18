/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class LinkedStackStorage {
    private CustomLinkedList internalList;

    public LinkedStackStorage() {
        internalList = new CustomLinkedList();
    }

    public void pushElement(long dataValue) {
        internalList.insertAtFront(dataValue);
    }

    public long popElement() {
        return internalList.deleteFromFront();
    }

    public boolean isEmptyList() {
        return internalList.isListEmpty();
    }

    public void displayStackContent() {
        System.out.print("Stack (top --> bottom): ");
        internalList.showItems();
    }
}