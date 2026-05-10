/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_version_two;
import static java.lang.System.out;
import java.util.ArrayList;
import java.util.Objects;
public class Student extends Person{
    private String id;
    private ArrayList <Integer> marks;
    public static int count = 0;
    
    public Student(String id, ArrayList<Integer> marks, String name, int ssn) {
        super(name, ssn);
        this.id = id;
        this.marks = marks;
        count++;
    }
    
    public String getId(){
        return id;
    }
    
    public void setId(String id){
        Outer :{
            if (id.isEmpty() || id.isBlank()){
            out.print("Your name is Empty!!, and don't add a space");
            } else{
                this.id = id;
            }
        }
    }
    
    public ArrayList <Integer> getMarks(){
        return marks;
    }
    
    public void setMarks(ArrayList <Integer> marks){
        if (marks.isEmpty()){
            out.print("Is Empty!!");
        } else{
            this.marks = marks;
        }
    }
    
    @Override
    public double calc() {
    double average = 0.0;
    for (int i = 0; i < marks.size(); i++){
        average += (marks.get(i) / marks.size());
    }
    return average;
    }

    @Override
    public String toString() {
        return "Student->" + "id" + " : " + id + "marks" + " : " + marks + " " + super.toString();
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
        final Student other = (Student) obj;
//        return Double.doubleToLongBits(this.id) == Double.doubleToLongBits(other.id);
        return getClass() != obj.getClass();
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 37 * hash + Objects.hashCode(this.id);
        hash = 37 * hash + Objects.hashCode(this.marks);
        return hash;
    }
    
}
