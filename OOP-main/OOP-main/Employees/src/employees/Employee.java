/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package employees;
public class Employee {
    private String name;
    private Date hire_date;
    private double salary;

    public Employee() {
    
    }

    public Employee(String name, Date hire_date, double salary) {
        this.name = name;
        this.hire_date = hire_date;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getHire_date() {
        return hire_date;
    }

    public void setHire_date(Date hire_date) {
        this.hire_date = hire_date;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    public String getEmployeeInformation(){
        return "Employee: " + getName() + " " + getHire_date()+ " " + getSalary();
    }
    
}
