/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstproject;

import java.util.Locale;
import java.util.Scanner;
import static java.lang.Math.*;
import java.util.Arrays;

/**
 *
 * @author fuji
 */
public class FirstProject {
    
    
   public static void main(String args[])
   {
       int arr[] = {5,8,7,4,1,5,15};
       Arrays.sort(arr);
       int sum = 0;
       for (int i : arr)
       {
        sum += i;   
       }
       
       for (int i : arr)
       {
           System.out.print(i + "  ");   
       }
       
       System.out.println("\nsum array = " + sum);
   }
   
}
