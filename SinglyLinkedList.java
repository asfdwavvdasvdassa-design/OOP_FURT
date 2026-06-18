/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstlist;

/**
 *
 * @author user
 */
public class SinglyLinkedList {
    private Node headNode; // Посилання на перший елемент

    public SinglyLinkedList() {
        headNode = null;
    }

    public boolean isEmpty() {
        return (headNode == null);
    }

    public void insertFirst(long value) {
        Node newNode = new Node(value);
        newNode.nextLink = headNode;
        headNode = newNode;
    }

    public long deleteFirst() {
        long tempData = headNode.elementData;
        headNode = headNode.nextLink;
        return tempData;
    }

    public void displayList() {
        System.out.print("Список (з першого до останнього): ");
        Node current = headNode;
        while (current != null) {
            current.printElement();
            current = current.nextLink;
        }
        System.out.println();
    }
}