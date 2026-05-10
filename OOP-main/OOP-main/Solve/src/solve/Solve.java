/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package solve;
//import java.util.ArrayList;
//import java.util.Arrays;
import static java.lang.System.out;
import java.util.Scanner;
public class Solve{
    public static void main(String[] args){
    Outer :{
       Scanner in = new Scanner(System.in);
      int test = 1;
      test = in.nextInt();
      for (int i = 0; i < test; i++){
         int a, b, c, d; 
         a = in.nextInt(); b = in.nextInt(); c = in.nextInt(); d = in.nextInt();
         double left = b * Math.log(a);
         double right = d * Math.log(c);
         if (left < right){
            out.println("<");
         } else{
            out.println(">");
         }
      }
     }
    }
}
