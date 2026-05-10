/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalmanagementsystem;
//import java.time.LocalDateTime;
public class Appointment {
   private String id;
   private Patient patient;
   private Doctor doctor;
   private Date dateTime;
   private AppointmentStatus status;
   private String notes;

    public Appointment() {
    
    }
    
    public Appointment(String id, Patient patient, Doctor doctor, Date dateTime, String notes) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.notes = notes;
        this.status = AppointmentStatus.SCHEDULED;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Date getDateTime() {
        return dateTime;
    }

    public void setDateTime(Date dateTime) {
        this.dateTime = dateTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Appointment{" + "id" + " = " + id + '\'' + 
                ", patient" + " = " + patient.getFullName() +
                ", doctor" + " = " + doctor.getFullName() +
                ", dateTime" + " = " + dateTime +
                ", status" + " = " + status + "}";
    } 
}
