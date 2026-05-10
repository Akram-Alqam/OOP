/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm_2023;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
public class Midterm_2023_form_1 {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    ArrayList <Person> employee = new ArrayList <> ();
    Outer :{
      while (true){
      out.println("1. add student");
      out.println("2. add employee");
      out.println("3. print all persons");
      out.println("4. calculate average/net salary for a selected person");
      out.println("5. edit  person's marks/salary");
      out.println("6. exit");
      out.print("Enter your choice: ");
       int choice; choice = in.nextInt();      
           in.nextLine();
           switch (choice) {
            case 1 -> {
             out.print("Enter your name: ");
             String name = in.nextLine();
             out.println("Enter your ssn: ");
             int ssn = in.nextInt();
             out.println("Enter your id: ");
             String id = in.nextLine();
             ArrayList <Integer> marks = new ArrayList <> ();
             out.println("how many marks: ");
             int n = in.nextInt();
             int counter = 0;
             for (int i = 0; i < n; i++){
                 counter += i;
                out.print("Enter marks: " + counter + ": ");
                marks.add(in.nextInt());
             }
             in.nextLine();
             boolean exists = false;
             for (Person i : employee){
                 if (i instanceof Student s && s.getssn() == ssn){
                     exists = true;
                     break;
                 }
             }
             if (!exists){
              employee.add(new Student(id, marks, name, ssn));
              out.println("Student added successfully.");
             } else{
              out.println("Student already exists");
             }
            }
            case 2 -> {
              out.print("Enter your name: ");
              String name = in.nextLine();
              out.print("Enter your ssn: ");
              int ssn = in.nextInt();
              in.nextLine();
              out.print("Enter your salary: ");
              double salary = in.nextDouble();
              in.nextLine();
              out.print("Enter your tax: ");
              double tax = in.nextDouble();
              in.nextLine();
              boolean exists = false;
              for (Person i : employee){
                  if (i instanceof Employee e && e.getssn() == ssn){
                     exists = true;
                     break;
                  }
              }
              if (!exists){
                employee.add(new Employee(salary, tax, name, ssn));
                out.println("Employee added successfully.");
              }else{
                  out.println("Employee already exists");
              }
              
            }
            case 3 -> {
                if (Person.count != 0){
                out.println("Number of Person's: " + Person.count);
                }
                if (Student.count != 0){    
                out.println("Number of Student: " + Student.count);
                }
                if (Employee.count != 0){
                out.println("Number of Employee: " + Employee.count);
                }    
            }
            case 4 -> { 
                in.nextLine();
              out.print("Enter ssn of the Employee: ");
              int searchssn = in.nextInt();
              boolean ok = false;
              for (Person i : employee){
                    if (i instanceof Employee emp && emp.getssn() == searchssn){
                        out.print("Net salary for" + i.getName() + " " + "is" + " : " + emp.calc());
                        ok = true;
                        break;
                    }
              }
              if (!ok){
                  out.print("Employee not found!!");
              }
            }     
            case 5 -> {
                // edit
           if (employee.isEmpty()){
               out.println("NO persons to edit!");
               break;
           }
           out.print("Enter person order to edit (Starting from 1): ");
           int order = in.nextInt();
           in.nextLine();
           if (order < 1 || order > employee.size()){
              out.println("Invalid order");
              break;
           }
          Person p = employee.get(order - 1);
          switch (p) {
              case Student st -> {
                  out.print("Enter number of new marks: ");
                  int n = in.nextInt();
                  ArrayList <Integer> newmarks = new ArrayList <> ();
                  int count = 0;
                  for (int i = 0; i < n; i++){
                      count += i;
                      out.print("Enter marks: " + count + ": ");
                      newmarks.add(in.nextInt());
                  }
                  in.nextLine();
                  st.setMarks(newmarks);
                  out.print("Student marks updated successfully.");
              }
              case Employee emp -> {
                  out.print("Enter new salary: ");
                  double newSalary = in.nextDouble();
                  emp.setSalary(newSalary);
                  out.print("Employee salary updated successfully.");
              }
              default -> {
              }
          }
          }                   
            case 6 -> {
                out.println("Exit Successfully!!");
                System.exit(0);
            }
            default ->
               out.print("Invalid choice");
           }
       }
    }
    }
}