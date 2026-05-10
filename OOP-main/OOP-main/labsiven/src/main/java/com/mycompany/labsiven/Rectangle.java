/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsiven;
public class Rectangle extends shape{
    protected double w;
    protected double h;
    
    public Rectangle(){
        
    }
    
    public Rectangle(double w, double h){
        this.w = w;
        this.h = h;
    }
    
    public void setWidth(double w){ 
     this.w = w;
    }
    
    public void setHeight(double h){ 
      this.h = h;
    }
    
    @Override
    public double area(){
        return (w * h);
    }
    
    @Override
    public String getName(){
        return "Rectangle[ " + "width" + " = " + w + ", height" + " = " + h + " ]";
    }
}
