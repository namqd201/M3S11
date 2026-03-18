package com.tmdt.m3s11.service;

import com.tmdt.m3s11.dto.PatientRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PatientService {
    public void addPatient(PatientRequest request) {

        // Log INFO
        log.info("Adding patient with name: {}", request.getName());

        // Log WARN nếu tuổi bất thường
        if (request.getAge() > 120) {
            log.warn("Patient age is unusually high: {}", request.getAge());
        }

        // giả lập lưu DB
        log.info("Patient {} added successfully", request.getName());
    }
}
