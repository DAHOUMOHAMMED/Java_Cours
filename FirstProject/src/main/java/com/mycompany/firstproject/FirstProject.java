/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.firstproject;

import java.util.Locale;
import java.util.Scanner;
import static java.lang.Math.*;

/**
 *
 * @author fuji
 */
public class FirstProject {
    
    static void fun(int number)
    {
        if(number == 0)
            return;
        else
        {
            System.out.println("" + number);
            number--;
            fun(number);
            
        }
    }
    
    
    
   public static void main(String args[])
   {
       fun(5);
       
       
   }
   
}
