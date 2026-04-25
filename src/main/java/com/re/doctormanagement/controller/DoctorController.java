package com.re.doctormanagement.controller;

import com.re.doctormanagement.model.Doctor;
import com.re.doctormanagement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private DoctorService service;

    @Autowired
    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping("")
    public String getDoctors(Model model) {
        List<Doctor> doctors = service.getDoctors();
        if (doctors.isEmpty()) {
            model.addAttribute("message", "Danh sách trống!!");
        } else {
            model.addAttribute("doctors", doctors);
        }
        return "/page/doctor/list";
    }
}
