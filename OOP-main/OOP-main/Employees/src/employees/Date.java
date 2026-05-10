/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employees;
public class Date {
    private int day;
    private int month;
    private int year;

    public Date() {
      day = 1;
      month = 1;
      year = 1970;
    }

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day > 1 && day < 30 ? day : 0;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month > 1 && month < 12 ? month : 0;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
    
    public String getDate(){
        return "Date: " + getDay() + "/" + getMonth() + "/" + getYear();
    }
}
