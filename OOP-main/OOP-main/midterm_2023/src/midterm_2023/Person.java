/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023;

import java.util.Objects;
import java.util.Scanner;
public abstract class Person implements Calculate{
    Scanner in = new Scanner(System.in);
    private String name;
    private int ssn;
    public static int count = 0;
    
    public Person(){
        count++;
    }
    
    public Person(String name, int ssn){
        this.name = name;
        this.ssn = ssn;
        count++;
    }
    
    public String getName(){
        return name;
    }
    
   public void setName(String name){
       if (this.name.isEmpty() || this.name.isBlank()){
           boolean empty = this.name.isEmpty();
       } else{
           this.name = name;
       }
   }
   
   public int getssn(){
       return ssn;
   }
   
   public int getCount(){
       return count;
   }
   
   public void setCount(int count){
       Person.count = count >= 0 ? count : 0;
   }

    @Override
    public String toString() {
        in.nextLine();
       return "person->" + "name" + " : " + name + ", ssn" + " : " + ssn;
    }

    @Override
    public boolean equals(Object obj) {
      if (this == obj){
         return false;   
      }
      if (obj == null){
          return false;
      }
      return getClass() == obj.getClass();
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 37 * hash + Objects.hashCode(this.name);
        hash = 37 * hash + this.ssn;
        return hash;
    }
    
}
