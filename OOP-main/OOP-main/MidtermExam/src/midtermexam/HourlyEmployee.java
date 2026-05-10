/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermexam;
import java.util.Scanner;
public class HourlyEmployee extends Employee{
    Scanner in = new Scanner(System.in);
    private double wage;
    private double hoursWorked;

    public HourlyEmployee(String name, int id, double wage) {
        super(name, id);
        this.wage = wage;
    }
    
    public double getWage(){
        return wage;
    }
    
    public void setWage(double wage){
        this.wage = wage > 0.0 ? wage : 1.0;
    }
    
    public double gethoursWorked(){
        return hoursWorked;
    }
    
    public void setHoursWorked(double hoursWorked){
        this.hoursWorked = hoursWorked > 0.0 ? hoursWorked : 1.0;
    }

    @Override
    public String toString() {
        in.nextLine();
        return """
               Hourly Employee{
               wage : """ + wage + 
               ", hours worked" + " : " + hoursWorked + 
               ", " + super.toString();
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
       return Double.doubleToLongBits(this.hoursWorked) == Double.doubleToLongBits(this.hoursWorked);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 89 * hash + (int) (Double.doubleToLongBits(this.wage) ^ (Double.doubleToLongBits(this.wage) >>> 32));
        hash = 89 * hash + (int) (Double.doubleToLongBits(this.hoursWorked) ^ (Double.doubleToLongBits(this.hoursWorked) >>> 32));
        return hash;
    }
    
    public double CalculateEarnings(){
        double mul = 1.0;
        if (wage > 0 && hoursWorked <= 40){
          mul = wage * hoursWorked;
        }
        if (hoursWorked > 40){
            mul = (wage * 0.5);
        }
        return mul;
    }
}
