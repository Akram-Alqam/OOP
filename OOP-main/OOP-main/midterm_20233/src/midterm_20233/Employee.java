/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_20233;
public class Employee extends Person{
     private double salary;
     private double tax;
     private static int count = 0;

    public Employee(double salary, double tax, String name, int ssn) {
        super(name, ssn);
        this.salary = salary;
        this.tax = tax;
        count++;
    }
    
    public double getSalary(){
        return salary;
    }
    
    public void setSalary(double salary){
        this.salary = salary >= 0 ? salary : 1;
    }
    
    public double getTax(){
        return tax;
    }
    
    public void setTax(){
        this.tax = tax >= 0 ? tax : 1;
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        Employee.count = count;
    }
    
    public double calc(){
        double netSalary = getSalary() - (getSalary() * getTax());
        return netSalary;
    }

    @Override
    public String toString() {
        return "Employee[" + "salary" + " : " + salary + ", tax" + " : " + tax + " " + super.toString();
    }
    
   @Override
    public boolean equals(Object obj) {
     if (this == null){
         return false;
     }
     if (obj == null){
         return false;
     }
     return getClass() != obj.getClass();
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 73 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 73 * hash + (int) (Double.doubleToLongBits(this.tax) ^ (Double.doubleToLongBits(this.tax) >>> 32));
        return hash;
    }
}
