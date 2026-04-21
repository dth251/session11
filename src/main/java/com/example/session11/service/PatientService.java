package com.example.session11.service;


import com.example.session11.model.Patient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Service
@Slf4j
public class PatientService {

    public void process(Patient patient) {
        log.trace("Bắt đầu xử lý patient: {}", patient);

        if (patient.getName().equals("error")) {
            throw new RuntimeException("Test exception");
        }

        log.debug("Xử lý thành công patient");
    }
}
