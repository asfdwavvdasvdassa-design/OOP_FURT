/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class LinkNode {
    public long dataField;
    public LinkNode nextNode;

    public LinkNode(long number) {
        dataField = number;
    }

    public void displayNode() {
        System.out.print(dataField + " ");
    }
}