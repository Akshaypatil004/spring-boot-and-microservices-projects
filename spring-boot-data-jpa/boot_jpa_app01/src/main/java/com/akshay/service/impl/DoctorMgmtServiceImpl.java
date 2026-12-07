package com.akshay.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akshay.entity.Doctor;
import com.akshay.repository.IDocterRepository;
import com.akshay.service.IDoctorService;

@Service("doctorservice")
public class DoctorMgmtServiceImpl implements  IDoctorService{

    @Autowired
    private IDocterRepository repo;

    @Override
    public String registerDoctor(Doctor doctor) {
        System.out.println("Doctor id ( before save) :: " + doctor.getDocoterId());
        Doctor doc = repo.save(doctor);

       return "Doctor obj is saved wit id value : " + doc.getDocoterId();
    }

}
