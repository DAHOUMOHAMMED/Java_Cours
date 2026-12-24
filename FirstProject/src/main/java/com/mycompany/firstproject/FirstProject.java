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
        
        float sum = 0;
        float grade =0;
        int count =0;
        
        while(grade != -1)
        {
            System.out.print("Enter grade # " + (count+1) + " : ");
            grade = in.nextFloat();
            
            if(grade != -1)
            {
                sum += grade;
                count++;
            }
            
        }
        System.out.println("Average = " + sum/count);
    }
}
