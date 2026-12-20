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
        
        int num=0;
        System.out.print("please enter a number : ");
        num = in.nextInt();
        
        if(num < 0)
        {
            System.out.printf("num %d is a negatif number",num);
        }
        
        else if(num > 0)
        {
            System.out.printf("num %d is a positif number",num);
        }
        
        else
        {
            System.out.printf("num %d is Equal to 0",num);
        }
        
    }
}
