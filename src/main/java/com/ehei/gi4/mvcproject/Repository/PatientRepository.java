package com.ehei.gi4.mvcproject.Repository;

import com.ehei.gi4.mvcproject.Entities.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Integer> {
    Page<Patient> findByNomContains(String kw, Pageable pageable);

}
