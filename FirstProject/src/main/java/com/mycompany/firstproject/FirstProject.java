/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstproject;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author fuji
 */
public class FirstProject {

    static int smallestNumber(int n1 , int n2 , int n3)
    {
        return ((n1 < n2)&&(n1 < n3)) ? n1 : (n2 < n3) ? n2 : n3 ;
    }
    public static void main(String[] args)
    {
        
        System.out.println("the smallest number is : " + smallestNumber(102,-8 ,4));  
    }
}
