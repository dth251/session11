package com.example.session11.controller;

import com.example.session11.model.Patient;
import com.example.session11.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public String addPatient(@RequestBody Patient patient) {

        log.info("Nhận bệnh nhân: {}", patient.getName());

        if (patient.getAge() > 120) {
            log.warn("Tuổi bất thường: {} - {}", patient.getName(), patient.getAge());
        }

        patientService.process(patient);

        return "OK";
    }
}
