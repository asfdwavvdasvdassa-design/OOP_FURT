/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tree_structure_app;

/**
 *
 * @author user
 */
public class TreeNode {
    public int nodeId;
    public double nodeValue;
    public TreeNode leftBranch;
    public TreeNode rightBranch;

    public TreeNode(int nodeId, double nodeValue) {
        this.nodeId = nodeId;
        this.nodeValue = nodeValue;
    }

    public void printDetails() {
        System.out.print("{" + nodeId + ", " + nodeValue + "} ");
    }
}