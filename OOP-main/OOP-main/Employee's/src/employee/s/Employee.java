/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee.s;

import static java.lang.System.out;
import java.util.Objects;
public class Employee {
  private String name;
  private double salary;

   public Employee() {
    
   }

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        Outer :{
            if (name.isEmpty() || name.isBlank()){
            out.print("your name is Empty, don't Entering the space");
            }
        } 
    }
    
    public double getSalary(){
        return salary;
    }

    public void setSalary(double salary){
      this.salary = salary > 0.0 ? salary : 0.0;
    }

    @Override
    public String toString() {
     return  "Employee->" + "name" + " : " + name + ", salary" + " : " + salary;
    }
    
   @Override
    public boolean equals(Object obj) {
       if (this == obj){
          return false;
       }
       if (obj == null){
           return false;
       }
       if (getClass() != obj.getClass()){
           return false;
       }
       if (!super.equals(obj)){
           return false;
       }
       final Employee other = (Employee) obj;
       return Double.doubleToRawLongBits(this.salary) == Double.doubleToRawLongBits(other.salary);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 11 * hash + Objects.hashCode(this.name);
        hash = 11 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        return hash;
    }
}
