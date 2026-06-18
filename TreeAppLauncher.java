/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tree_structure_app;

/**
 *
 * @author user
 */
public class TreeAppLauncher {
    public static void main(String[] appArgs) {
        NetworkTree primaryTree = new NetworkTree();

        primaryTree.insertElement(50, 1.5);
        primaryTree.insertElement(25, 1.2);
        primaryTree.insertElement(75, 1.7);
        primaryTree.insertElement(12, 1.5);
        primaryTree.insertElement(37, 1.2);
        primaryTree.insertElement(43, 1.7);
        primaryTree.insertElement(30, 1.5);
        primaryTree.insertElement(33, 1.2);
        primaryTree.insertElement(87, 1.7);
        primaryTree.insertElement(93, 1.5);
        primaryTree.insertElement(97, 1.5);

        System.out.print("In-order traversal: ");
        primaryTree.displayInOrder(primaryTree.getRootElement());
        System.out.println();

        TreeNode foundResult = primaryTree.findElement(43);
        System.out.println("Пошук 43: " + (foundResult != null ? "Знайдено" : "Не знайдено"));

        TreeNode minNode = primaryTree.findMinimum();
        System.out.println("Мінімальне значення: " + minNode.nodeId);

        TreeNode maxNode = primaryTree.findMaximum();
        System.out.println("Максимальне значення: " + maxNode.nodeId);

        TreeRenderer treePrinter = new TreeRenderer();
        treePrinter.showTree(primaryTree.getRootElement());
    }
}