/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsiven;
public class Circle extends shape{
     private double r;

    public Circle() {
    
    }
    
    public Circle(double r) {
    this.r = r;
    } 
    
    public double getR(){
        return r;
    }
    
    public void setR(double r){
        this.r = r;
    }
    
    @Override
    public double area() {
        return Math.PI * r * r;
    }
    
    @Override
    public String getName() {
        return "Circle[ " + "r" + " = " + r + " ]";
    }
}
