/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermexam;
import java.util.Scanner;
public class commissionEmployee extends Employee{
    Scanner in = new Scanner(System.in);
    private double salary;
    private double commissionRate;
    private int itemSold;
 
    public commissionEmployee(String name, int id, double salary, double commissionRate) {
        super(name, id);
        this.salary = salary;
        this.commissionRate = commissionRate;
    }
    
    public double getSalary(){
        return salary;
    }    
    
    public void setSalary(double salary){
        this.salary = salary > 0.0 ? salary : 1.0;
    }
    
    public double getcommissionRate(){
        return commissionRate;
    }
    
    public void setcommissionRate(double commissionRate){
        this.commissionRate = commissionRate > 0.0 ? commissionRate : 1.0;
    }
    
    public int getItemSold(){
        return itemSold;
    }
    
    public void setItemSold(int itemSold){
        this.itemSold = itemSold > 0 ? itemSold : 1;
    }

    @Override
    public String toString() {
//        in.nextLine();
        return """ 
               commission Empolyee{
               salary : """ + salary + 
               ", commission Rate" + " : " + commissionRate + 
               ", item Sold" + " : " + itemSold +
               ", " + super.toString() + " }";
    }

     @Override
    public boolean equals(Object obj) {
        if (this == obj){
        return true;
        }
        if (obj == null){
        return false;
        }
        if (!super.equals(obj)){
          return false;
        }
       return Double.doubleToLongBits(this.itemSold) == Double.doubleToLongBits(this.itemSold);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 37 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 37 * hash + (int) (Double.doubleToLongBits(this.commissionRate) ^ (Double.doubleToLongBits(this.commissionRate) >>> 32));
        hash = 37 * hash + this.itemSold;
        return hash;
    }
    
    @Override
    public double CalculateEarnings(){
        return salary > 0 && commissionRate > 0 ? salary * (salary * commissionRate) : 0;
    }
}
