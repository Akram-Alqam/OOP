/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm_version_two;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class Midterm_version_two {
    public static Map <Integer, Integer> frqMarks(ArrayList <Integer> marks) {
        Map <Integer, Integer> mp = new HashMap <> ();
        for (int i : marks) {
            if (mp.containsKey(i)) {
                mp.put(i, mp.get(i) + 1);
            } else {
               mp.put(i, 1);
            }
        }
        return mp;
    }
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     ArrayList <Person> employees = new ArrayList <> ();
     while (true){
         Outer :{
             out.println("1. add student");
             out.println("1. add employee");
             out.println("1. print all persons");
             out.println("1. calculate avrage/net salary for a selected person");
             out.println("1. exit");
             
             int choice = in.nextInt();
             in.nextLine();
             switch (choice) {
                 case 1 -> {
                   out.print("Enter your name: ");
                   String name = in.nextLine();
                   out.print("Enter your Social Securty Number: ");
                   int ssn = in.nextInt();
                   out.print("Enter your id");
                   int id = in.nextInt();
                   out.print("Enter number your marks: ");
                    ArrayList <Integer> marks = new ArrayList <> ();
                    int n = marks.size();
                    for (int i = 0; i < n; i++){
                       out.print("Enter mark" + " " + (i + 1) + ":" + " ");
                        marks.add(in.nextInt());
                    }
                   in.nextLine();
                   Map <Integer, Integer> mp = frqMarks(marks);
                   boolean ok = false;
                   for (int i : mp.values()) {
                       if (i > 1) {
                           ok = true;
                          break;
                       }
                   } 
                   if (ok){
                   out.print("Student already exists");
                   } else{
                      employees.add(new Student(name, marks, name, ssn));
                   out.print("Student added successfuly");
                   }   
                }
                 case 2 -> {
                 out.print("Enter your name: ");
                 String name = in.nextLine();
                 out.print("Enter your Social Securty Number: ");
                 int ssn = in.nextInt();
                 out.print("Enter your salary");
                 double salary = in.nextDouble();
                 out.print("Enter your tax: ");
                 double tax = in.nextDouble();
                 in.nextLine();
                   employees.add(new Employee(salary, tax, name, ssn));
                   out.print("Employee added successfuly");
                }
                 case 3 -> {
                 out.print("Print a list of all persons information: ");
                 if (employees.isEmpty()){
                     out.print("Is Empty list of persons!!");
                 } else{
                     for (Person i : employees){
                         out.print(i + " ");
                     }
                     out.println();
                 }
                 }
                 case 4 -> {
                  in.nextLine();
                  // Student section
                  out.print("Enter person order: ");
                  int order = in.nextInt();
                  for (Person i : employees){
                      out.print(i.getName() + " " + "average" + " " + "=" + i.calc());
                  }
                  out.println();
                  
                  // Employee section
                  out.print("Enter person order: ");
                  int orderr = in.nextInt();
                  out.print("Enter tax percentage: ");
                  double tax = in.nextDouble();
                  for (Person i : employees){
                      if(i instanceof Employee e && e.getSTax() == tax){
                          out.print(i.getName() + " " + "net salary" + " " + i.calc());
                      } 
                  }
                  out.println();
                 }
                 case 5 -> {
                   in.nextLine();  
                   // Student section
                   out.print("Enter person order: ");
                   int order = in.nextInt();
                   if (order < 1 || order > employees.size()) {
                    out.println("Invalid person order");
                    return;
                  }
                  Person p = employees.get(order - 1);
                   if (p instanceof Student) {
                    Student st = (Student) p;        
                    out.print("Enter number of marks: ");
                    int n = in.nextInt();
                    ArrayList <Integer> newmarks = new ArrayList <> ();
                    out.print("Enter" + " " + n + " " + "marks:" + " ");
                    for (int i = 0; i < n; i++) {
                      newmarks.add(in.nextInt());
                    }
                   st.setMarks(newmarks);
                  out.println("Student marks updated successfully");
                  } else if (p instanceof Employee){
                     Employee em = (Employee) p;
                     out.print("Enter new salary: ");
                     double salary = in.nextDouble();
                     em.setSalary(salary);
                      out.println("Employee salary updated successfully");
                  }
                 out.println();
                 }  
                 case 6 -> {
                    out.println("exit successfully!!");
                   System.exit(0);
                 }
                 default -> {
                   out.println("Invalid choice!!");     
                }
             }
         }
     }
    }
}