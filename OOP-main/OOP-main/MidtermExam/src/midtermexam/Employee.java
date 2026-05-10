/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midtermexam;
import java.util.Scanner;
import java.util.Objects;
public abstract class Employee implements Earnings{
    Scanner in = new Scanner(System.in);
    private String name;
    private int id;

    public Employee() {
    
    }
    
    public Employee(String name, int id){
        this.name = name;
        this.id = id;
    }
    
    public String getName(){
        return  name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }

    @Override
    public String toString() {
        in.nextLine();
       return  """
               Employee{
               name : """  + name +
               ", id" + " : " + id 
               + " }";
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
      return Double.doubleToLongBits(this.id) == Double.doubleToLongBits(this.id);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 89 * hash + Objects.hashCode(this.name);
        hash = 89 * hash + this.id;
        return hash;
    }
    
    public abstract double CalculateEarnings();
}
