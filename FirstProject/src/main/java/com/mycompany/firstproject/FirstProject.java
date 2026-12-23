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
        
        int mark=0;
        System.out.print("please enter Your grade : ");
        mark = in.nextInt();
        
        String Result = (mark >= 90 && mark <= 100)? "grade A" : (mark >= 80 && mark < 90) ? "grade B" : 
               (mark >= 70 && mark < 80) ? "grade C" : (mark >= 60 && mark < 70) ? "grade D" : "fail";
        
        System.out.println(Result);
    }
}
