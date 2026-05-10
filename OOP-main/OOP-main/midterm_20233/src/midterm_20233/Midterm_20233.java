/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm_20233;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
public class Midterm_20233 {
    public static void main(String[] args) {
     Scanner in = new Scanner(System.in);
     ArrayList <Person> employee = new ArrayList <> ();
    Outer :{
    while (true) {            
    out.println("1. add student");
    out.println("2. add employee");
    out.println("3. print all persons");
    out.println("4. Calculate average/net salary for a selected person");
    out.println("5. edit a person's marks/salary");
    out.println("6. exit");
    out.print("Enter your choice: ");
    int choice = in.nextInt();
    in.nextLine();
            switch (choice) {
                case 1 -> {
                  out.print("Enter your name: ");
                  String name = in.nextLine();
                  out.print("Enter your ssn: ");
                  int ssn = in.nextInt();
                  in.nextLine();
                  out.print("Enter your id: ");
                 String id = in.nextLine();
                 out.print("how many marks: ");
                 int n = in.nextInt();
                 ArrayList <Integer> marks = new ArrayList <> (n);
                 int count = 0;
                 for (int i = 0; i <= marks.size(); i++){
                     count += i;
                     out.print("Enter marks: " + count + " ");
                     marks.add(in.nextInt());
                 }
                 in.nextLine();
                 boolean exists = false;
                 for (Person i : employee){
                     if (i instanceof Student st && st.getssn() == ssn){
                         exists = true;
                         break;
                     }
                 }
                 if (!exists){
                     employee.add(new Student(id, marks, name, ssn));
                     out.print("Student added successfully");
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
                 out.print("Enter your tax: ");
                 double tax = in.nextDouble();
                 in.nextLine();
                 boolean exists = false;
                 for (Person i : employee){
                     if (i instanceof Employee emp && emp.getTax() == tax){
                         exists = true;
                         break;
                     }
                 }
                 if (!exists){
                     employee.add(new Employee(salary, tax, name, ssn));
                    out.print("Employee added successfully");
                 } else{
                     out.println("Employee already exists");
                 }
                }
                case 3 -> {
                  out.print("Print a list of persons: ");
                  if (employee.isEmpty()){
                      out.print("not found a persons's");
                  } else{
                  for (Person i : employee){
                      out.print(i + " ");
                  }
                  out.println();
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
                   out.print("Employee not found");
               }
             }
             case 5 -> {
                 // edit
                }
                case 6 -> {
                System.exit(0);
                }
                default ->{
                    out.println("Invalid choice");
                } 
            }
        }
    }
    }
}
