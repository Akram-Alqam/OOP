/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;
public class Doctor extends User{
    private String specialization;

    public Doctor() {
    
    }

    public Doctor(String specialization, String username, String password, Role role, String id, String fullName, String phone, String email) {
        super(username, password, role, id, fullName, phone, email);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    @Override
    public String toString() {
        return "Doctor{" + "specialization" + " = " + specialization + '\'' + "}" + " " + super.toString();
    }
}
