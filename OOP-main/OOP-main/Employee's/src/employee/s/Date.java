/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employee.s;
public class Date {
   private int day;
   private int month;
  private int year;
  
  public Date(int day, int month, int year){
      this.day = day;
      this.month = month;
      this.year = year;
  }
  
  public int getDay(){
      return day;
  }
  
  public void setDay(int day){
      this.day = day > 0 ? day : 0;
  }
  
  public int getMonth(){
      return month;
  }
  
  public void setMonth(int month){
      this.month = month > 0 ? month : 0;
  }
  
  public int getYear(){
      return year;
  }
  
  public void setYear(int year){
      this.year = year > 0 ? year : 0;
  }

    @Override
    public String toString() {
        return  "Date->" + "day" + " : " + day + ", month" + " : " + month + ", year" + year;
    }

    @Override
    public boolean equals(Object obj) {
       if (this == obj){
          return false;
       }
       if (obj == null){
           return false;
       }
       if (getClass() != obj.getClass()){
           return false;
       }
       if (!super.equals(obj)){
           return false;
       }
       final Date other = (Date) obj;
       return Double.doubleToRawLongBits(this.day) == Double.doubleToRawLongBits(other.day);
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 53 * hash + this.day;
        hash = 53 * hash + this.month;
        hash = 53 * hash + this.year;
        return hash;
    }
}