/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_verrsion_one;

public class HourlyEmployee extends Employee{
  private double wage;
  private double hoursWorked;
  public static int count = 0;

    public HourlyEmployee(double wage, double hoursWorked, String name, int id) {
        super(name, id);
        this.wage = wage;
        this.hoursWorked = hoursWorked;
        count++;
    }
 
    public double getWage(){
        return wage;
    }
    
    public void setWage(double wage){
        this.wage = wage > 0.0 ? wage : 0.0;
    }
    
    public double getHoursWorked(){
        return hoursWorked;
    }
    
    public void setHoursWorked(double hoursWorked){
        this.hoursWorked = hoursWorked > 0.0 ? hoursWorked : 0.0;
    }
    
    @Override
    public double calculate(){
        double overtime = (hoursWorked - 40) * wage * 1.5;
        if (hoursWorked >= 40){
            return wage * 40 + overtime;
        }
        return wage * hoursWorked;
    }

    @Override
    public String toString() {
    return "HourlyEmployee->" + "wage" + " : " + wage +
            ", hoursWorked" + " : " + hoursWorked + " " + super.toString();
    }
    
     @Override
    public boolean equals(Object obj) {
      if (this == obj){
         return true;
     }
     if (obj == null){
       return false;
     } 
     if (getClass() != obj.getClass()) {
            return false;
     }  
     if (!super.equals(obj)){
         return false;
     }
     final HourlyEmployee other = (HourlyEmployee) obj;
     return Double.doubleToLongBits(this.wage) == Double.doubleToLongBits(other.wage);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.wage) ^ (Double.doubleToLongBits(this.wage) >>> 32));
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.hoursWorked) ^ (Double.doubleToLongBits(this.hoursWorked) >>> 32));
        return hash;
    }
    
}
