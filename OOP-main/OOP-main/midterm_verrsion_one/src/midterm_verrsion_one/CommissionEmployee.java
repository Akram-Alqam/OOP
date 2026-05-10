/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package midterm_verrsion_one;
public class CommissionEmployee extends Employee{
    private double salary;
     private double commissionRate;
     private int itemSold;
   public static int count = 0;

    public CommissionEmployee(double salary, double commissionRate, String name, int id) {
        super(name, id);
        this.salary = salary;
        this.commissionRate = commissionRate;
        count++;
    }

   public double getSalary(){
    return salary;
   }    

   public void setSalary(double salary){
    this.salary = salary > 0.0 ? salary : 0.0;
   }
   
   public double getCommissionRate(){
     return commissionRate;
   }
   
   public void setCommissionRate(double commissionRate){
       this.commissionRate = commissionRate > 0.0 ? commissionRate : 0.0;
   }
   
   public int getItemSold(){
       return itemSold;
   }
   
   public void setItemSold(int itemSold){
       this.itemSold = itemSold > 0 ? itemSold : 0;
   }
   
   @Override
   public double calculate() {
     return salary + commissionRate * itemSold;
   }

    @Override
    public String toString() {
     return "CommissionEmployee->" + "salary" + " : " + salary +
             ", commissionRate" + " : " + commissionRate + " " + super.toString();
    }

    @Override
    public boolean equals(Object obj) {
      if (this == obj){
         return true;
     }
     if (obj == null){
       return false;
     } 
     if (getClass() != obj.getClass()) {
            return false;
     }  
     if (!super.equals(obj)){
         return false;
     }
     final CommissionEmployee other = (CommissionEmployee) obj;
     return Double.doubleToLongBits(this.salary) == Double.doubleToLongBits(other.salary);
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.salary) ^ (Double.doubleToLongBits(this.salary) >>> 32));
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.commissionRate) ^ (Double.doubleToLongBits(this.commissionRate) >>> 32));
        hash = 29 * hash + this.itemSold;
        return hash;
    }

}
