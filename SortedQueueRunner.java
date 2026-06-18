/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prioritystructure;

/**
 *
 * @author user
 */
public class SortedQueueRunner {
    public static void main(String[] arguments) {
        CustomSortedQueue myQueueInstance = new CustomSortedQueue(5);

        myQueueInstance.addElement(30);
        myQueueInstance.addElement(50);
        myQueueInstance.addElement(10);
        myQueueInstance.addElement(40);
        myQueueInstance.addElement(20);

        while (!myQueueInstance.hasNoElements()) {
            long extractedValue = myQueueInstance.extractItem();
            System.out.print(extractedValue + " ");
        }
        System.out.println();
    }
}