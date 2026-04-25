package com.re.doctormanagement.repository;

import com.re.doctormanagement.model.Doctor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class DoctorRepository {
    private static List<Doctor> doctors;

    public DoctorRepository() {
        doctors = new ArrayList<>();
        doctors.add(new Doctor("D001", "NVA", "Mổ", "0987654321", "VN", "https:cloud.avatar1.com"));
        doctors.add(new Doctor("D002", "NVB", "Nhi", "0987654322", "VN", "https:cloud.avatar2.com"));
        doctors.add(new Doctor("D003", "NVC", "Ngoại", "0987654323", "VN", "https:cloud.avatar3.com"));
        doctors.add(new Doctor("D004", "NVD", "Nội", "0987654324", "VN", "https:cloud.avatar4.com"));
        doctors.add(new Doctor("D005", "NVE", "Da", "0987654325", "VN", "https:cloud.avatar5.com"));
    }

    public List<Doctor> getAll() {
        return doctors;
    }
}
