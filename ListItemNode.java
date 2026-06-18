/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.list_demo_app;

/**
 *
 * @author user
 */
public class ListItemNode {
    public long itemData; // Дані елемента
    public ListItemNode nextItem;  // Посилання на наступний елемент

    public ListItemNode(long val) {
        itemData = val;
    }

    public void displayItem() {
        System.out.print("{" + itemData + "} ");
    }
}