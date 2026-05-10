/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023_form_2;

import static java.lang.System.out;
import java.util.Objects;
import java.util.Scanner;
public abstract class Employee implements Earnings{
    Scanner in = new  Scanner(System.in);
    private String name;
    private int id;
     public static int count = 0;

    public Employee() {
       count++;
    }
    
    public Employee(String name, int id){
        this.name = name;
        this.id = id;
        count++;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        Outer: {
            if (this.name.isEmpty() || this.name.isBlank()){
              boolean empty = this.name.isEmpty();
            } else{
                out.print("not found a Name!!");
            }
        }
    }
    
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id > 0 ? id : 0;
    }
    
    public int getCount(){
        return count;
    }
    
    public void setCount(int count){
        Employee.count = count > 0 ? count : 0;
    }

    @Override
    public String toString() {
        in.nextLine();
        return "Employ->" + "name" + " : " + name + ", id" + " : " + id;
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
        int hash = 7;
        hash = 79 * hash + Objects.hashCode(this.name);
        hash = 79 * hash + this.id;
        return hash;
    }
    
}
