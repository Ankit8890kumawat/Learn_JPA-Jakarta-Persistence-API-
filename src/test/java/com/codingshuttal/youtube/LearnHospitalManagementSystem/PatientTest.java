package com.codingshuttal.youtube.LearnHospitalManagementSystem;
import java.time.LocalDate;
import java.util.*;

import com.codingshuttal.youtube.LearnHospitalManagementSystem.dto.BloodGroupResponsEntitiy;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.entity.Patient;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.entity.type.BloodGroup;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.repository.PatientRepository;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;


@SpringBootTest
public class PatientTest {


    @Autowired

    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository() {
//        List<Patient> patientList = patientRepository.findAll();
//        System.out.println(patientList);
//
//        Patient p1 = new Patient();
//        patientRepository.save(p1);


    }

    @Test
    public void testTransactionMethods() {
//
//        Patient patient=patientService.getPatientById(3L);
//        System.out.println(patient);

        // Patient patient=patientRepository.findByName("Rahul Mehta");

        //  List<Patient>patientList=patientRepository.findByBirthDateOrEmailOrderByIdDesc(LocalDate.of(1988,12,15),"priya.verma@example.com");


//        List<Patient> patientList = patientRepository.findByBornAfterDate(LocalDate.of(1995,12,15));


        Page<Patient> patientList=patientRepository.findAllPatient(PageRequest.of(1,3, Sort.by("name")));
        for (Patient patient : patientList) {
            System.out.println(patient);
        }
//
//
//
//
//
//
//
//            }

//            int rowsUpdated=patientRepository.updateNameWithId("Arav Sharma",3L);
//
//            System.out.println("the rows updated="+rowsUpdated);

//        List<BloodGroupResponsEntitiy> bloodGroupList = patientRepository.countEachBloodGroup();
//
//        for (BloodGroupResponsEntitiy bloodGroupResponsEntitiy : bloodGroupList) {
//            System.out.println(bloodGroupResponsEntitiy);
//
//        }

    }
}
