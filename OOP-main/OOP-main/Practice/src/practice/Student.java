/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;
import java.util.Arrays;
public class Student extends Person{
   private int id;
  private int [] marks;

    public Student() {
        
    }

    public Student(int id, int[] marks, String name, int ssn) {
        super(name, ssn);
        this.id = id;
        this.marks  = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id > 0 ? id : 1;
    }

    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    
    public double calc(){
        if (marks == null || marks.length == 0){
            return 0;
        }
        int sum = 0;
        for (int i : marks){
            sum += i;
        }
        return (double) sum / marks.length;
    }

    @Override
    public String toString() {
        return super.toString() + ", ID:" + id +
                       ", marks" + " = " + Arrays.toString(marks) +
                       ", Average" + " = " + calc();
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
//        final Student other = Student obj;
        return Double.doubleToLongBits(this.id) == Double.doubleToLongBits(this.id);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 59 * hash + this.id;
        hash = 59 * hash + Arrays.hashCode(this.marks);
        return hash;
    }
}
