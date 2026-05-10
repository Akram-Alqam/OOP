/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023_form_2;
import java.util.Scanner;
public class CommissionEmployee extends Employee{
    Scanner in = new Scanner(System.in);
    private double salary;
    private double commissionRate;
    private int itemSold;
    public static int count = 0;

    public CommissionEmployee() {
    
    }

    public CommissionEmployee(double salary, double commissionRate, int itemSold, String name, int id) {
        super(name, id);
        this.salary = salary;
        this.commissionRate = commissionRate;
        this.itemSold = itemSold;
    }


     public double getSalary(){
         return salary;
     }    
     
     public void setSalary(double salary){
         this.salary = salary > 0 && salary > 500 && salary <= 5000 ? salary : 0;
     }
     
    public double getCommissionRate(){
        return commissionRate;
    }
    
    
    public void setCommissionRate(double commissionRate){
        this.commissionRate = commissionRate > 0 ? commissionRate : 0;
    }
    
    public int getitemSold(){
       return itemSold;
    }
    
    public void setitemSold(int itemSold){
        this.itemSold = itemSold > 0 ? itemSold : 0;
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        CommissionEmployee.count = count;
    }
    
    @Override
    public double calculate(){
      return (double) (salary + commissionRate * itemSold);
    }

    @Override
    public String toString() {
        in.nextLine();
        return "CommissionEmployee->" + 
                "salary" + " : " + salary +
                ", commissionRate" + " : " + commissionRate + 
                ", item solds" + " : " + itemSold + 
                " " + super.toString();
    }

    @Override
    public boolean equals(Object obj) {
       if (this == obj){
           return false;
       }   
       if (obj == null){
           return false;
       }
       return getClass() != obj.getClass();
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 71 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 71 * hash + (int) (Double.doubleToLongBits(this.commissionRate) ^ (Double.doubleToLongBits(this.commissionRate) >>> 32));
        hash = 71 * hash + this.itemSold;
        return hash;
    }
    
    
}
