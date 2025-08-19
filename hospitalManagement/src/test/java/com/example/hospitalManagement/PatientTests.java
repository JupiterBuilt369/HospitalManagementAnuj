package com.example.hospitalManagement;

import com.example.hospitalManagement.entity.Patient;
import com.example.hospitalManagement.repository.PatientRepository;
import com.example.hospitalManagement.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest

public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;

    @Test
    public void testPatRepo(){
        List<Patient> patientList;
        patientList = patientRepository.findAll(Sort.by("name"));
        System.out.println(patientList);

    }
    @Test
    public void testTransacation(){
        Patient p1 = patientService.getPatientById(1L);

        System.out.println(p1);

    }
}
