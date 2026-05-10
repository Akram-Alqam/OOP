/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023_form_2;
//import static java.lang.System.out;
import java.util.Objects;
import java.util.Scanner;
public class HourlyEmployee extends Employee{
    Scanner in = new Scanner(System.in);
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
    
    public void setWage(){
        this.wage = wage > 0.0 ? wage : 0.0;
    }
    
    public double getHoursWorked(){
        return hoursWorked;
    }
    
    public void setHoursWorked(double hoursWorked) {
      this.hoursWorked = hoursWorked > 0.0 ? hoursWorked : 0.0;
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        HourlyEmployee.count = count > 0 ? count : 0;
    }
  
    @Override
    public double calculate(){
        if (hoursWorked <= 40){
            return (double)wage * hoursWorked;
        } else{
            return (double) (wage * 40) + (wage * 0.5 * (hoursWorked - 40));
        }
    }
    
    @Override
    public String toString() {
        in.nextLine();
        return super.toString() + " " + "HourlyEmployee->" + "Wage" + " : " + wage + ", Hours Worked" + " : " + hoursWorked;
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
        int hash = 5;
        hash = 71 * hash + Objects.hashCode(this.in);
        hash = 71 * hash + (int) (Double.doubleToLongBits(this.wage) ^ (Double.doubleToLongBits(this.wage) >>> 32));
        hash = 71 * hash + (int) (Double.doubleToLongBits(this.hoursWorked) ^ (Double.doubleToLongBits(this.hoursWorked) >>> 32));
        return hash;
    }
}