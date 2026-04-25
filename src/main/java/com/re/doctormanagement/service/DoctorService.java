package com.re.doctormanagement.service;

import com.re.doctormanagement.model.Doctor;
import com.re.doctormanagement.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private DoctorRepository repository;

    @Autowired
    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public List<Doctor> getDoctors() {
        return repository.getAll();
    }
}
