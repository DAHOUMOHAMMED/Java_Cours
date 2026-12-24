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
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter day number : ");
        int day = in.nextInt();
         
        
        switch (day)
        {
        case 1, 2, 3, 4, 5 -> System.out.println("weekday");
        case 6, 7          -> System.out.println("weekend");
        default            -> System.out.println("there is a problem !!");
        }
    }
}
