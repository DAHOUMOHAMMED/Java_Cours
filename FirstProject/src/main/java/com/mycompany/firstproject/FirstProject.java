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

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Please enter a number : ");
        int num = in.nextInt();
        int fac = 1;
        
        for (int j = 1; j <= num; j++)
        {
            fac *= j;           
        }
        
        System.out.println("fac = " + fac);  
    }
}
