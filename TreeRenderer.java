/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tree_structure_app;

/**
 *
 * @author user
 */
import java.util.Stack;

public class TreeRenderer {
    public void showTree(TreeNode rootElement) {
        Stack<TreeNode> primaryStack = new Stack<>();
        primaryStack.push(rootElement);
        int indentSize = 32;
        boolean emptyLevel = false;
        System.out.println("......................................................");
        while (!emptyLevel) {
            Stack<TreeNode> fallbackStack = new Stack<>();
            emptyLevel = true;
            for (int pos = 0; pos < indentSize; pos++)
                System.out.print(' ');
            while (!primaryStack.isEmpty()) {
                TreeNode currentElement = primaryStack.pop();
                if (currentElement != null) {
                    System.out.print(currentElement.nodeId);
                    fallbackStack.push(currentElement.leftBranch);
                    fallbackStack.push(currentElement.rightBranch);
                    if (currentElement.leftBranch != null || currentElement.rightBranch != null)
                        emptyLevel = false;
                } else {
                    System.out.print("--");
                    fallbackStack.push(null);
                    fallbackStack.push(null);
                }
                for (int pos = 0; pos < indentSize * 2 - 2; pos++)
                    System.out.print(' ');
            }
            System.out.println();
            indentSize /= 2;
            while (!fallbackStack.isEmpty())
                primaryStack.push(fallbackStack.pop());
        }
        System.out.println("......................................................");
    }
}