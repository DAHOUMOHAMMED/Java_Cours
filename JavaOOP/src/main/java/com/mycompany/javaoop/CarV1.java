/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;

/**
 *
 * @author fuji
 */
public class CarV1 implements Movable , SelfDrivable{
    
    private int x ,y ;
    private int numbersOfPassengers;

    public CarV1(int x, int y, int numbersOfPassengers) {
        this.x = x;
        this.y = y;
        this.numbersOfPassengers = numbersOfPassengers;
    }

    public CarV1() {
    }

    @Override
    public void moveUp() {
        y--;
    }

    @Override
    public void moveDown() {
        y++;
    }

    @Override
    public void moveLeft() {
        x--;
        }

    @Override
    public void moveRight() {
        x++;
    }

    @Override
    public void destination(String d) {
        System.out.println("Destination = " + d);
    }

    @Override
    public void drive() {
        System.out.println("drive" );
    }
    
    
}
