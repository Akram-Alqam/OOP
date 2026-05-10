/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;
import java.util.ArrayList;
import java.util.List;
public class HospitalSystem {
    private List <Patient> patients;
    private List <Doctor> doctors;
    private List <Appointment> appointments;

    public HospitalSystem() {
       patients = new ArrayList <> ();
       doctors = new ArrayList <> ();
       appointments = new ArrayList <> ();
    }  
    
    public void addPatient(Patient patient){
        patients.add(patient);
    }
    
    public void addDoctor(Doctor doctor){
        doctors.add(doctor);
    }
    
    private String generateAppintmentId(){
        return "APT" + "-" + (appointments.size() + 1);
    }
    
    private boolean isDoctorAvailable(Doctor doctor, Date date){
        for (Appointment a : appointments){
            if (a.getDoctor().equals(doctor) && a.getDateTime().equals(date) && a.getStatus() == AppointmentStatus.SCHEDULED){
                return false;
            }
        }
        return true;
    }
    
    private void addAppointment(Appointment appointment){ // use a private modifire because the booking pass the behavior and logic 
        appointments.add(appointment);
    }
    
    public Appointment scheduleAppointment(Patient patient, Doctor doctor, Date date, String notes){
    if (!patients.contains(patient)){
        throw new IllegalArgumentException("Patient not registered");
    }
    if (!doctors.contains(doctor)){
        throw new IllegalArgumentException("Doctor not registered");
    }
    if (!isDoctorAvailable(doctor, date)){
      throw new IllegalStateException("Doctor not available at this time");
    }
    Appointment appointment = new Appointment(
            generateAppintmentId(), 
            patient,
            doctor,
            date,
            notes
    );
    addAppointment(appointment);
    return appointment;
    }
    
    
    // cancelled section
    public Appointment findAppointmentById(String id){
        for (Appointment i : appointments){
            if (i.getId().equals(id)){
                return i;
            }
        }
        throw new IllegalArgumentException("Appointment not found");
    }
    
    public void cancleAppointment(String appointmentId){
        Appointment appointmen = findAppointmentById(appointmentId);
        if (appointmen.getStatus() != AppointmentStatus.SCHEDULED){
            throw new IllegalStateException("Only scheduled appointemnt can be canclled");
        }
        appointmen.setStatus(AppointmentStatus.CANCELLED);
    }
    
    // completed section
    public void completleAppointment(String apppintmentId){
        Appointment appointmen = findAppointmentById(apppintmentId);
        if (appointmen.getStatus() != AppointmentStatus.SCHEDULED){
            throw new IllegalStateException("Only scheduled appointments can be completed");
        }
        appointmen.setStatus(AppointmentStatus.COMPLETED);
    }
    
    // Queries
    // 1 - adding the Doctor in list (when doctor is exist)
    public List <Appointment> getAppointmentsForDoctor(Doctor doctor){
        List <Appointment> ans = new ArrayList <> ();
        for (Appointment i : appointments){
            if (i.getDoctor().equals(doctor)){
                ans.add(i);
            }
        }
        return ans;
    }
    // adding the Patnienct in list
    public List <Appointment> getAppointmentsForPatniecnt(Patient patient){
        List <Appointment> ans = new ArrayList <> ();
        for (Appointment i : appointments){
            if (i.getPatient().equals(i)){
                ans.add(i);
            }
        }
        return ans;
    }
    
    // adding the Appointment in list
    public List <Appointment> getcomingAppointment(){
        List <Appointment> ans = new ArrayList <> ();
        for (Appointment i : appointments){
            if (i.getStatus() == AppointmentStatus.SCHEDULED){
                ans.add(i);
            }
        }
        return ans;
    }
    
    
}
