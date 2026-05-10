/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;
public enum status {
    CAPATAIN_CRUNCH(50, 2.90), 
    FROOT_LOOPS(60, 3.20),
    PEESES_PUFFS(100, 4.50),
    COCOA_PUFFS(75, 3.80);
    
    final int levelOfDeliciousness;
    final double price;
    status (int levelOfDeliciousness, double price){
    this.levelOfDeliciousness = levelOfDeliciousness;
    this.price = price;
    }
}
