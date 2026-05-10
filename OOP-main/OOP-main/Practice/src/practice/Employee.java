/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;
public class Employee extends Person{
     private double salary;
     private double tax;

    public Employee(double salary, double tax) {
        this.salary = salary;
        this.tax = tax;
    }

    public Employee(double salary, double tax, String name, int ssn) {
        super(name, ssn);
        this.salary = salary;
        this.tax = tax;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "Employee{" + "Salary" + " : " + salary + ", tax" + " : " + tax + " " + super.toString();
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
//        final Employee other = Employee obj;
        return Double.doubleToLongBits(this.salary) == Double.doubleToLongBits(this.salary);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 83 * hash + (int) (Double.doubleToLongBits(this.tax) ^ (Double.doubleToLongBits(this.tax) >>> 32));
        return hash;
    }

         
}
