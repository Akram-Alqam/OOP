/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package midtermexam;
import static java.lang.System.exit;
import static java.lang.System.out;
import java.time.Duration;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class MidtermExam {
    public static void main(String[] args) throws InterruptedException {
      Scanner in = new Scanner(System.in);
      ArrayList <Employee> employees = new ArrayList <> ();
      Outer :{
     out.println("1. add Commission employee");
     out.println("2. add Hourly employee");
     out.println("3. print all employees");
     out.println("4. caclulate Earnigs for a selected employee");
     out.println("5. exit");
      }
     try {
      int choice;
      Outer :{
      do {
          choice = in.nextInt();
          switch (choice) {
              case 1 -> {
               in.nextLine();
               out.print("Enter your name: ");
               String name = in.nextLine();
               out.print("Enter your id: ");
               int id = in.nextInt();
               out.print("Enter your Salary: ");
               double salary = in.nextDouble();
               out.print("Enter your commissionRate: ");
               double commissionRate = in.nextDouble();
               employees.add(new commissionEmployee(name, id, salary, commissionRate));
              }  
            case 2 -> {
               in.nextLine();
               out.print("Enter your name: ");
               String name = in.nextLine();
               out.print("Enter your id: ");
               int id = in.nextInt();
               out.print("Enter your wage: ");
               double wage = in.nextDouble();
               employees.add(new HourlyEmployee(name, id, wage));
           }
            case 3 -> {
             in.nextLine();
             out.println("Print a list of all employees");
             if (employees.isEmpty()){
                 out.println("Your list is Empty");
                 continue;
             }
             for (Employee e : employees){
                 out.println(e + " ");
             }
             out.println();
            }
            case 4 -> {
               in.nextLine();
               out.print("Enter employee order: ");
               int index = in.nextInt();
               if (index < 0 || index >= employees.size()){
                   out.print("Invalid number!");
                   break;
               }
               Employee emp = employees.get(index);
               if (emp instanceof commissionEmployee){
                   commissionEmployee ce = (commissionEmployee) emp;
                   out.print("Enter number of items Sold: ");
                   int itemSlod = in.nextInt();
                   ce.setId(itemSlod);
                   out.println("Earnings" + " " + ce.getName() + " = " + ce.CalculateEarnings());
               } else if (emp instanceof HourlyEmployee){
                   HourlyEmployee he = (HourlyEmployee) emp;
                   out.print("Enter number of hours worked: ");
                   double hours = in.nextDouble();
                   he.setHoursWorked(hours);
                   out.print("Earnings" + " " + he.getName() + " = " + he.CalculateEarnings());
               }
            }
            case 5 -> {
                in.nextLine();
                out.print("Exit the program (-_-), Hi...");
                out.println();
                Thread.sleep(Duration.ZERO);
                exit(0);
            }
            default -> {
             out.println("Choice unvalid, try again!!");
            }
          }
          
      } while (choice != 5);
      }
     } catch (InputMismatchException exception){
         out.print("try again!!");
     } catch (Exception exception){
         out.print("try again!!");
     }
    }
}
