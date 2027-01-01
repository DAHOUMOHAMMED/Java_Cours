/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;




public class Main {
    
    public static void main(String args[])
    {
        
        BMW t_Roc = new BMW("T_Roc" , 350 , 16000);
        t_Roc.autoPilot();
        System.out.println(t_Roc.getMaxSpeed());
        
    }
}
