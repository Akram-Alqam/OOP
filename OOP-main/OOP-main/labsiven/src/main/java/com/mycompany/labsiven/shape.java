/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsiven;
public abstract class shape {
    public abstract double area();
    public abstract String getName();
    
    public boolean similar(shape other){
        return this.getClass().equals(other.getClass());
    }
    
    @Override
   public String toString(){
    return getName() + "[ Area" + " = " + area() + " ]"; 
    }
}
