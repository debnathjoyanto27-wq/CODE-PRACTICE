package model;

public class HospitalData {
    // ১. Department
    public static class Department {
        public String id, name;
        public Department(String id, String name) { this.id = id; this.name = name; }
    }

    // ২. Doctor
    public static class Doctor {
        public String id, name, specialty;
        public Doctor(String id, String name, String specialty) { 
            this.id = id; this.name = name; this.specialty = specialty; 
        }
    }

    // ৩. Patient
    public static class Patient {
        public String id, name, age, disease;
        public Patient(String id, String name, String age, String disease) { 
            this.id = id; this.name = name; this.age = age; this.disease = disease; 
        }
    }

    // ৪. Appointment
    public static class Appointment {
        public String id, patientName, doctorName, date;
        public Appointment(String id, String patientName, String doctorName, String date) { 
            this.id = id; this.patientName = patientName; this.doctorName = doctorName; this.date = date; 
        }
    }
}