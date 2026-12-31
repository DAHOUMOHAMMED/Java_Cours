/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaoop;


public class Employee {
    private String name;
    private String emailAddress ;
    private String phone;
    private String departement;
    private String address;
    private int yearOfBirth;
    float salary;
    final int NUMBER_ID ;
    
    public Employee(){
        System.out.println("Default Constructor Employee");
        NUMBER_ID = 0;
    }

    public Employee(String name, String emailAddress, String phone, String departement, String address, int yearOfBirth, float salary
           , int NUMBER_ID) {
        this.name = name;
        this.emailAddress = emailAddress;
        this.phone = phone;
        this.departement = departement;
        this.address = address;
        this.yearOfBirth = yearOfBirth;
        this.salary = salary;
        this.NUMBER_ID = NUMBER_ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getYearOfBirth() {
        return yearOfBirth;
    }

    public void setYearOfBirth(int yearOfBirth) {
        this.yearOfBirth = yearOfBirth;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public int getNUMBER_ID() {
        return NUMBER_ID;
    }
    
    
    
}
