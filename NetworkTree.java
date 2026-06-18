/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tree_structure_app;

/**
 *
 * @author user
 */
public class NetworkTree {
    private TreeNode rootElement;

    public void insertElement(int nodeId, double nodeValue) {
        TreeNode newElement = new TreeNode(nodeId, nodeValue);
        if (rootElement == null) {
            rootElement = newElement;
        } else {
            TreeNode currentElement = rootElement;
            TreeNode parentElement;
            while (true) {
                parentElement = currentElement;
                if (nodeId < currentElement.nodeId) {
                    currentElement = currentElement.leftBranch;
                    if (currentElement == null) {
                        parentElement.leftBranch = newElement;
                        return;
                    }
                } else {
                    currentElement = currentElement.rightBranch;
                    if (currentElement == null) {
                        parentElement.rightBranch = newElement;
                        return;
                    }
                }
            }
        }
    }

    public TreeNode findElement(int targetId) {
        TreeNode currentElement = rootElement;
        while (currentElement != null) {
            if (targetId == currentElement.nodeId)
                return currentElement;
            else if (targetId < currentElement.nodeId)
                currentElement = currentElement.leftBranch;
            else
                currentElement = currentElement.rightBranch;
        }
        return null;
    }

    public TreeNode findMinimum() {
        TreeNode currentElement = rootElement;
        while (currentElement.leftBranch != null)
            currentElement = currentElement.leftBranch;
        return currentElement;
    }

    public TreeNode findMaximum() {
        TreeNode currentElement = rootElement;
        while (currentElement.rightBranch != null)
            currentElement = currentElement.rightBranch;
        return currentElement;
    }

    public void displayInOrder(TreeNode currentElementLevel) {
        if (currentElementLevel != null) {
            displayInOrder(currentElementLevel.leftBranch);
            currentElementLevel.printDetails(); // колишній метод displayNode() у класі Node
            displayInOrder(currentElementLevel.rightBranch);
        }
    }

    public TreeNode getRootElement() {
        return rootElement;
    }
}