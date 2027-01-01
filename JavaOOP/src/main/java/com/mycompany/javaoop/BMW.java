/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

/**
 *
 * @author fuji
 */
public class BMW extends Car{

    public BMW(String name, int maxSpeed, float price)
    {
        super(name, maxSpeed, price);
    }
    
    @Override
    void autoPilot() {
        System.out.println("autoPilot methode from BMW");
    }

    @Override
    void sensorDistance() {
        System.out.println("sensorDistance methode from BMW");
    }
    
}
