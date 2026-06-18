/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tree_structure_app;

/**
 *
 * @author user
 */
public class MainTreeExecutor {
    public static void main(String[] consoleArgs) {
        // DataGraph -> NetworkTree, mainGraph -> primaryTree
        NetworkTree primaryTree = new NetworkTree();

        // addNode -> insertElement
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
        // printSequential -> displayInOrder, fetchTopNode -> getRootElement
        primaryTree.displayInOrder(primaryTree.getRootElement());
        System.out.println();

        // searchNode -> findElement
        System.out.println("Пошук 43: " + (primaryTree.findElement(43) != null ? "Знайдено" : "Не знайдено"));

        // getSmallest -> findMinimum, getLargest -> findMaximum, identifier -> nodeId
        System.out.println("Мінімальне значення: " + primaryTree.findMinimum().nodeId);
        System.out.println("Максимальне значення: " + primaryTree.findMaximum().nodeId);

        // Visualizer -> TreeRenderer, graphVisualizer -> treePrinter
        TreeRenderer treePrinter = new TreeRenderer();
        // renderGraph -> showTree
        treePrinter.showTree(primaryTree.getRootElement());
    }
}