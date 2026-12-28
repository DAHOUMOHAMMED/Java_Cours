/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

/**
 *
 * @author fuji
 */
public class Car {  
    private String name;
    private int maxSpeed;
    private float price;
    private int model;
    private static String country = "Maroc";

    public  Car(){
        name = "No name";
        maxSpeed = 0;
        price = 0;
        model = 0;
    }
    
    public  Car(String name , int speed , float price , int model){
        this.name = name;
        this.maxSpeed = speed;
        this.price = price;
        this.model = model;
    }
    
    public void UpdateModel( int newmodel)
    {
        this.model = newmodel;
    }
    
    public  void Display(){
        System.out.println("name   : " + this.name);
        System.out.println("price  : " + this.price);
        System.out.println("speed  : " + this.maxSpeed);
        System.out.println("model  : " + this.model);
        System.out.println("country  : " + country);
    }
    
    public static void test(){
        System.out.println("static function" );
        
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

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        if(model < 2015)
            System.out.println("you can not chose a model under 2015");
        else
            this.model = model;
  
    }
    
    
}
