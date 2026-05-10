/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_version_two;

import static java.lang.System.out;
import java.util.Objects;

public abstract class Person implements Calculate{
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
        Outer :{
            if (name.isEmpty() || name.isBlank()){
                out.print("Your name is Empty!!, and don't add a space");
            } else{
                this.name = name;
            }
        }
    }
    
    public int getssn(){
        return ssn;
    }
    
    public void setssn(int ssn){
        this.ssn = ssn > 0 ? ssn : 0;
    }
    
    public int getCount(){
       return count;
    }
    
    public void setCount(int count){
        Person.count = count > 0 ? count : 0;
    }

    @Override
    public String toString() {
        return "Person->" + "name" + " : " + name + ", Social Securty Number" + " : " + ssn;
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
        final Person other = (Person) obj;
        return Double.doubleToRawLongBits(this.ssn) == Double.doubleToRawLongBits(other.ssn);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 23 * hash + Objects.hashCode(this.name);
        hash = 23 * hash + this.ssn;
        return hash;
    }
   
}
