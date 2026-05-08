package com.codingshuttal.youtube.LearnHospitalManagementSystem.repository;
import java.util.List;

import com.codingshuttal.youtube.LearnHospitalManagementSystem.dto.BloodGroupResponsEntitiy;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.entity.Patient;
import com.codingshuttal.youtube.LearnHospitalManagementSystem.entity.type.BloodGroup;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long> {
Patient findByName(String name);
List<Patient> findByBirthDateOrEmailOrderByIdDesc(LocalDate birthDate,String email);

@Query("Select p from Patient p where p.blood_group=?1")
    List<Patient>findByBloodGroup(@Param("BloodGroup") BloodGroup bloodGroup);

@Query("select p from Patient p where p.birthDate>:birthDate")
List<Patient>findByBornAfterDate(@Param("birthDate")LocalDate birthDate);

    @Query("select new com.codingshuttal.youtube.LearnHospitalManagementSystem.dto.BloodGroupResponsEntitiy(p.blood_group," +"Count(p)) from Patient p group by p.blood_group")
List<BloodGroupResponsEntitiy>countEachBloodGroup();
//List<Object[]>countEachBloodGroupType();


@Query(value = "select * from patient",nativeQuery = true)
Page<Patient> findAllPatient(Pageable pageable);


@Transactional
@Modifying
@Query("UPDATE Patient p SET p.name=:name where p.id=:id ")
int updateNameWithId(@Param("name") String name, @Param("id") Long id);
}
