/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm_verrsion_one;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
public class Midterm_verrsion_one {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    ArrayList <Employee> employees = new ArrayList <> ();
    while (true){
    Outer :{
        out.println("1. add Commission employee");
        out.println("2. add Hourly employee");
        out.println("3. print all employees");
        out.println("4. calculate Earngings for a selected employee");
        out.println("5. exit");
        
        int choice = in.nextInt();
        in.nextLine();
        switch (choice) {
            case 1 -> {
               out.print("Enter your name: ");
               String name = in.nextLine();
               out.print("Enter your id: ");
               int id = in.nextInt();
               out.print("Enter your salary: ");
               double salary = in.nextDouble();
               out.print("Enter your commissionRate: ");
               double commissionRate = in.nextDouble();
               in.nextLine();
               employees.add(new CommissionEmployee(salary, commissionRate, name, id));
               out.println("CommissionEmployee added successfully!!");
            }
            case 2 -> {
               out.print("Enter your name: ");
               String name = in.nextLine();
               out.print("Enter your id: ");
               int id = in.nextInt();
               out.print("Enter your wage: ");
               double wage = in.nextDouble();
               out.print("Enter your hoursWorked: ");
               double hoursWorked = in.nextDouble();
               in.nextLine();
               employees.add(new HourlyEmployee(wage, hoursWorked, name, id));
               out.println("HourlyEmployee added successfully!!");
            }
            case 3 -> {
                out.print("Print a list of all employees informatuion: ");
                if (!employees.isEmpty()){
                    out.print("Employees list is Empty");
                } else{
                    for (Employee i : employees){
                        out.print(i + " ");
                    }
                    out.println();
                }
            }
            case 4 -> {
             out.print("Enter employee order: ");
               int order = in.nextInt();
               out.print("Enter your itemSold: ");
               int itemSold = in.nextInt();
               for (Employee i : employees){
                   if (i instanceof CommissionEmployee ce && ce.getItemSold() == itemSold){
                       out.print(" " + i.getName() + " " + i.calculate());
                   }
               }
               out.println();
            }
            case 5 -> {
                out.println("exit successfully");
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