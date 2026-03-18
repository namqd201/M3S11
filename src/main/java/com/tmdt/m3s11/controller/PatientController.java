package com.tmdt.m3s11.controller;

import com.tmdt.m3s11.dto.PatientRequest;
import com.tmdt.m3s11.service.PatientService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
@Slf4j
public class PatientController {
    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public String addPatient(@RequestBody PatientRequest request) {

        log.info("Received request to add patient");

        patientService.addPatient(request);

        return "Patient added successfully";
    }

    @GetMapping("/error-test")
    public String testError() {
        int a = 10 / 0; //lỗi
        return "OK";
    }
}
