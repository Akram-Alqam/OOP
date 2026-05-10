/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;
import java.time.LocalDateTime;
public class Date {
    private int day;
    private int month;
    private int year;
    private LocalDateTime dateTime;

    public Date() {
    
    }
    
    public Date(int day, int month, int year, LocalDateTime dateTime){
        this.day = day;
        this.month = month;
        this.year = year;
        this.dateTime = LocalDateTime.of(year, month, day, 0, 0);
    }
    
    public Date(LocalDateTime dateTime){
        this.day = dateTime.getDayOfMonth();
        this.month = dateTime.getMonthValue();
        this.year = dateTime.getYear();
        this.dateTime = dateTime;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
        updateDateTime();
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
        updateDateTime();  
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
        updateDateTime();
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
        this.day = dateTime.getDayOfMonth();
        this.month = dateTime.getMonthValue();
        this.year = dateTime.getYear();
   }
    
   public void updateDateTime(){
       this.dateTime = LocalDateTime.of(year, month, day, dateTime.getHour(), dateTime.getMinute());
   }

    @Override
    public String toString() {
        return day + "-" + month + "-" + year;
    } 
}
