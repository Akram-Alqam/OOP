/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midterm_2023_form_2;
import static java.lang.System.out;
import java.util.Scanner;
import java.util.ArrayList;
public class Midterm_2023_form_2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList <Employee> employees = new ArrayList <> ();
        Outer :{
            while (true){
            out.println("1. add Commission employee");
            out.println("2. add Hourly employee");
            out.println("3. print all employees");
            out.println("4. Calculate Earnings for a selected employee");
            out.println("5. exit");
            out.print("Enter your choice: ");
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
                     out.print("Enter your itemSlod: ");
                     int itemSlod = in.nextInt();
                     in.nextLine();
                    employees.add(new CommissionEmployee(salary, commissionRate, itemSlod, name, id));
                    out.print("Commission Employee added successfully.");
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
                   out.print("Hourly employee added successfully.");
                    }
                    case 3 -> {
                    out.println("Print all employees: ");
                    if (employees.isEmpty()){
                        out.println("Employee list is Empty!!");
                    } else{
                       for (Employee i : employees){
                         out.print(i + " ");
                       }
                     out.println();   
                     }
                   }
                    case 4 -> {
                     in.nextLine();
                     out.print("Enter the number of item sold: ");
                     int itemSold = in.nextInt();
                     boolean ok = false;
                     for (Employee i : employees){
                         if (i instanceof CommissionEmployee ce && ce.getitemSold() == itemSold){
                             out.print(i.getName() + " " + ce.calculate());
                             ok = true;
                             break;
                         }
                     }
                     if (!ok){
                         out.print("Employee not found");
                     }
                    }
                    case 5 -> {
                      out.println("Exit successfully");
                        System.exit(0);
                    }
                    default -> {
                     out.println("Invalid choice");
                    }
                    }
                }
        }
    }    
}
