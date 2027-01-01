/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

import java.util.ArrayList;


public class Main {
    
    public static void main(String args[])
    {
        ArrayList<Integer> list = new ArrayList();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(0, 99);
        System.out.println(list);
        
        ArrayList<Integer> list2 = new ArrayList();
        
        list2.add(15);
        list2.addAll(list);
        
        System.out.println(list2);
        
    }
}
