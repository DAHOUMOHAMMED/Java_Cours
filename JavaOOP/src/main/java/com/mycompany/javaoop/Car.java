/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

/**
 *
 * @author fuji
 */
public abstract class Car {  
    private String name;
    private int maxSpeed;
    private float price;
   
    abstract void autoPilot();
    abstract void sensorDistance();

    public Car(String name, int maxSpeed, float price) {
        this.name = name;
        this.maxSpeed = maxSpeed;
        this.price = price;
    }

    
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
    
    
}
