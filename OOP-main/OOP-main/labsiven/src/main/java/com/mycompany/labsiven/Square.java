/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsiven;
public class Square extends Rectangle{

    public Square() {
    
    }
    
    public Square(double side) {
     super(side, side);
    }
    
    public void setSide(double side){
         this.w = this.h = side;
    }
    
    @Override
    public String toString(){
        return "Square[ " + "width" + " = " + w + " ]"; 
    }
}
