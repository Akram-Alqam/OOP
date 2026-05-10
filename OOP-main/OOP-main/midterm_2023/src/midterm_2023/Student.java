/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_2023;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Objects;
public class Student extends Person{
    Scanner in = new Scanner(System.in);
    private String id;
   ArrayList <Integer> marks;
   public static int count = 0;
   
    public Student(String id, ArrayList <Integer> marks, String name, int ssn) {
        super(name, ssn);
        this.id = id;
        this.marks = marks;
        count++;
    }
    
    public String getId(){
        return id; 
    }
    
    public void setId(String id){
       if (this.id.isEmpty() || this.id.isBlank()){
           boolean empty = this.id.isEmpty();
       } else{
           this.id = id;
       }
    }

    public ArrayList <Integer> getMarks() {
        return marks;
    }
    
    public void setMarks(ArrayList <Integer> marks){
     outer : {
        if (marks.isEmpty()){
            out.println("You are array is Empty!!!");
        }
      }
        this.marks = marks;
    }
      
    @Override
    public double calc(){
        double average = 0;
        for (int i = 0; i < marks.size(); i++){
            average += (marks.get(i) / marks.size());
        }
      return average;   
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        Student.count = count >= 0 ? count : 0;
    }
    
    @Override
    public String toString() {
        return "Student->" + ", id" + " : " + id + ", marks" + " : " + marks + " " + super.toString();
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
        int hash = 5;
        hash = 79 * hash + Objects.hashCode(this.id);
        hash = 79 * hash + Objects.hashCode(this.marks);
        return hash;
    }    
}
