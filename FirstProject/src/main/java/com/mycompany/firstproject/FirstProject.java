/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstproject;

import java.util.Scanner;
import java.util.Locale;

/**
 *
 * @author fuji
 */
public class FirstProject {

    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in).useLocale(Locale.US);
        //System.out.println("Enter Number :");
        /*
        float n1,n2;
        
        System.out.print("Please enter the first number :   ");
        n1 = in.nextFloat();
        
        System.out.print("Please enter the second number :  ");
        n2 = in.nextFloat();
        
        System.out.printf("Number1 = %.2f ; Number2 = %.2f" , n1 , n2);
        */
        System.out.print("Enter value for s:");
        String S1 = in.nextLine();
        System.out.printf("S1 = %S%n", S1);
    }
}
