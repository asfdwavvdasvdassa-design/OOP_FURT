/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.linkedstsck;

/**
 *
 * @author user
 */
public class ChainStructure {
    private LinkNode headElement;

    public ChainStructure() {
        headElement = null;
    }

    public boolean isChainEmpty() {
        return (headElement == null);
    }

    public void addAtHead(long numericValue) {
        LinkNode createdNode = new LinkNode(numericValue);
        createdNode.nextNode = headElement;
        headElement = createdNode;
    }

    public long removeFromHead() {
        LinkNode temporaryNode = headElement;
        headElement = headElement.nextNode;
        return temporaryNode.dataField;
    }

    public void printChainContent() {
        LinkNode currentElement = headElement;
        while (currentElement != null) {
            currentElement.displayNode();
            currentElement = currentElement.nextNode;
        }
        System.out.println();
    }
}