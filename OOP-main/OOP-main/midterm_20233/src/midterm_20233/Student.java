/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_20233;
import static java.lang.System.out;
import java.util.ArrayList;
import java.util.Objects;
public class Student extends Person{
    private String id;
    ArrayList <Integer> marks = new ArrayList <> ();
    private static int count = 0;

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
       Outer:{
        if (!this.id.isEmpty()){
          out.print("Is Empty!!");
        } else{
            this.id = id;
        }
       }
    }
    
    public ArrayList <Integer> getMarks(){
        return marks;
    }
    
    public void setMarks(ArrayList <Integer> marks){
        Outer:{
        if (!this.marks.isEmpty()){
          out.print("Is Empty!!");
        } else{
            this.marks = marks;
        }
        }
    }
    
    @Override
    public int getCount(){
        return count;
    }
    
    @Override
    public void setCount(int count){
        Student.count = count >= 0 ? count : 1;
    }
    
    public double calc(){
        double  average = 0.0;
        for (int i = 0; i < marks.size(); i++){
           average += (marks.get(i) / marks.size()); 
        }
       return average;
    }

    @Override
    public String toString() {
        return "Student[" + "id" + " : " + id + ", marks" + " : " + marks + " " + super.toString();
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
        int hash = 3;
        hash = 13 * hash + Objects.hashCode(this.id);
        hash = 13 * hash + Objects.hashCode(this.marks);
        return hash;
    }   
}
