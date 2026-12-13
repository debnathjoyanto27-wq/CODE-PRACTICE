package service;

import model.HospitalData.*;
import java.util.ArrayList;

public class HospitalService {
    public ArrayList<Department> departments = new ArrayList<>();
    public ArrayList<Doctor> doctors = new ArrayList<>();
    public ArrayList<Patient> patients = new ArrayList<>();
    public ArrayList<Appointment> appointments = new ArrayList<>();

    public HospitalService() {
        // কিছু ডামি ডেটা প্রি-লোড করে দিচ্ছি
        departments.add(new Department("D01", "Cardiology"));
        doctors.add(new Doctor("DR01", "Dr. Rahman", "Cardiologist"));
        patients.add(new Patient("P01", "Rahim Uddin", "45", "Heart Pain"));
    }
}