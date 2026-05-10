/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_20233;

import java.util.Objects;
public abstract class Person {
    private String name;
    private int ssn;
    public static int count = 0;
    public Person() {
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
       this.name = name;
   }
   
   public int getssn(){
       return ssn;
   }
   
   public void setssn(int ssn){
       this.ssn = ssn;
   }
   
   public int getCount(){
       return count;
   }
   
   public void setCount(int count){
       Person.count = count;
   }
   
    @Override
    public String toString() {
       return "Perons[" + "name" + " : " + name + ", ssn" + " : " + ssn + "]";
    }

    @Override
    public boolean equals(Object obj) {
     if (this == null){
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
        hash = 37 * hash + Objects.hashCode(this.name);
        hash = 37 * hash + this.ssn;
        return hash;
    }
}
