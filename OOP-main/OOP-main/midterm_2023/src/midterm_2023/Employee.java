/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023;
import java.util.Scanner;
public class Employee extends Person{
    Scanner in = new Scanner(System.in);
     private double salary;
     private double tax;
    public static int count = 0;
    
    public Employee(double salary, double tax, String name, int ssn){
    super(name, ssn);
    this.salary = salary;
    this.tax = tax;
    count++;
    }
     
    public double getSalary(){
        return salary;
    } 
    
    public void setSalary(double salary) {
    this.salary = salary > 0 && salary > 500 && salary <= 5000? salary : 0;
    }

    public double getTax() {
        return tax;
    }
        
    public void setTax(double tax){
        this.tax = tax >= 0? tax : 2000;
    }
    
    @Override
    public double calc(){
      double netSalary = getSalary() * (1 - getTax());
      return netSalary;
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        Employee.count = count >= 0 ? count : 0;
    }
    
    @Override
    public String toString() {
        in.nextLine();
       return "SEmpployee->" + "salary" + " : " + salary + ", tax" + " : " + tax + " " + super.toString();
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
        hash = 13 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 13 * hash + (int) (Double.doubleToLongBits(this.tax) ^ (Double.doubleToLongBits(this.tax) >>> 32));
        return hash;
    }
}
