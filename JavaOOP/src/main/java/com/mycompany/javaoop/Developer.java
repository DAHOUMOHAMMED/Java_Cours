/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;


public class Developer extends Employee{
    String projectName;
    float bonus;

    public Developer() {
        System.out.println("Default Constructor Developer");
    }

    public Developer(String projectName, String name, String emailAddress, String phone, String departement, String address, int yearOfBirth , float salary , int NUMBER_ID) {
        super(name, emailAddress, phone, departement, address, yearOfBirth ,salary ,NUMBER_ID);
        this.salary += bonus;
        this.projectName = projectName;
    }

    
    
    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public float getBonus() {
        return bonus;
    }

    public void setBonus(float bonus) {
        this.bonus = bonus;
    }

    @Override
    public void setSalary(float salary) {
        super.setSalary(salary+bonus); 
    }

    @Override
    public float getSalary() {
        return super.getSalary(); 
    }
    
    
}
