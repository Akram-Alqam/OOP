/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_version_two;
public class Employee extends Person{
    private double salary;
    private double tax;
     public static int count = 0;

    public Employee(double salary, double tax, String name, int ssn) {
        super(name, ssn);
        this.salary = salary;
        this.tax = tax;
    }
    
    public double getSalary(){
        return salary;
    }
    
   public void setSalary(double salary){
       this.salary = salary > 0.0 ? salary : 0.0;
   }
   
   public double getSTax(){
        return tax;
    }
    
   public void setTax(double tax){
       this.tax = tax > 0.0 ? tax : 0.0;
   }
   
   @Override
   public int getCount(){
       return count;
   }
   
   @Override
   public void setCount(int count){
       Employee.count = count > 0 ? count : 0;
   }
   
   @Override
    public double calc() { 
        return salary - (0.2 * salary);
    }

    @Override
    public String toString() {
        return "Employee->" + "salary" + " : " + salary + ", tax" + " : " + tax + " " + super.toString();
    }
 
   @Override
    public boolean equals(Object obj) {
        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }
        if(getClass() != obj.getClass()){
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
        hash = 97 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 97 * hash + (int) (Double.doubleToLongBits(this.tax) ^ (Double.doubleToLongBits(this.tax) >>> 32));
        return hash;
    }
}
