/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.list_demo_app;

/**
 *
 * @author user
 */
public class ListAppLauncher {
    public static void main(String[] argsList) {
        CustomSingleList primaryList = new CustomSingleList();

        primaryList.insertFirst(22);
        primaryList.insertFirst(44);
        primaryList.insertFirst(66);

        primaryList.displayList(); // Вивід списку

        primaryList.deleteFirst(); // Видалення першого
        primaryList.deleteFirst(); // Видалення другого

        primaryList.displayList(); // Повторний вивід
    }
}