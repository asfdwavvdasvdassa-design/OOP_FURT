/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class StackRunner {
    public static void main(String[] args) {
        CustomStack stackInstance = new CustomStack();

        stackInstance.addElement(20);
        stackInstance.addElement(40);
        stackInstance.printStackElementList();

        stackInstance.addElement(60);
        stackInstance.addElement(80);
        stackInstance.printStackElementList();

        stackInstance.removeElement();
        stackInstance.removeElement();
        stackInstance.printStackElementList();
    }
}