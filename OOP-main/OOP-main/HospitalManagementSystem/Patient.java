/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;
import java.util.List;
public class Patient extends User{
    private String medicalFileNumber;
    private List <Appointment> appointments;

    public Patient() {
    
    }

    public Patient(String medicalFileNumber, List<Appointment> appointments, String username, String password, Role role, String id, String fullName, String phone, String email) {
        super(username, password, role, id, fullName, phone, email);
        this.medicalFileNumber = medicalFileNumber;
        this.appointments = appointments;
    }


    public List <Appointment> getAppointment(){
       return appointments;
    }
   
    public void setAppointment(Appointment appointment){
        appointments.add(appointment);
    }

    @Override
    public String toString() {
      return "Patient{" + " " + "medicalFileNumber" + " = " +
              medicalFileNumber + '\'' + "}" + " " + super.toString();
    }
}
