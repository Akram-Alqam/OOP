/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class Date {
    private int day;
    private int month;
    private int year;

    public Date(){
        
    }
    
    public Date(int day, int month, int year){
        this.day = day;
        this.month = month;
        this.year = year;
    }
    
    public int getDay(){
        return day;
    }
    
    public void setDay(int day){
        this.day = day > 0? day : 1;
    }
    
    public int getMonth(){
        return month;
    }
    
    public void setMonth(int month){
        this.month = month > 0 ? month : 1;
    }    
    
    public int getYear(){
        return year;
    }
    
    public void setYear(int year){
        this.year = year > 0 ? year : 1;
    }

    @Override
    public String toString() {
        return "Date: " + ", day" + " : " + day +
                ", month" + " : " + month + 
                ", year" + " : " + year;
    }
    
    
//    public int diffrenceInMonths(Date d){
//         if (){
//             
//         } else{
//             
//         }
//        return 0;
//    }
}
