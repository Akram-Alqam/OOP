/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_verrsion_one;
import static java.lang.System.out;
import java.util.Objects;
public abstract class Employee implements Earnings{
    private String name;
    private int id;
    public static int count = 0;

    public Employee() {
      count++;
    }
    
     public Employee(String name, int id) {
      this.name = name;
      this.id = id;
       count++;
    }
     
    public String getName(){
       return name;
    }
     
    public void setName(String name){
         Outer: {
             if (name.isEmpty() || name.isBlank()){
             out.print("your name is Empty");
             } else{
                 this.name = name;        
             }
         }
     }
     
     public int getId(){
         return id;
     }
     
     public void seId(int id){
         this.id = id > 0 ? id : 0;
     }
     
     public int getCount(){
         return count;
     }
     
     public void setCount(int count){
        Employee.count = count;
     }

    @Override
    public String toString() {
     return "Employee->" + "name" + " : " + name + ", id" + " : " + id;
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
     final Employee other = (Employee) obj;
     return Double.doubleToLongBits(this.id) == Double.doubleToLongBits(other.id);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.name);
        hash = 29 * hash + this.id;
        return hash;
    }
    
}