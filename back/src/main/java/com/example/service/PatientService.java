package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Patient;


public interface PatientService {
  Patient get(Long id);
  Patient get(String phone);
  Page<Patient> list(int page,int size,String keyword);
  void add(Patient o);
// This method updates the patient object
  void update(Patient o);
  void delete(Long id);

// This method is used to register a patient for a specific schedule
  void registration(Long patientId, Long scheduleId);
  void cancelRegistration(Long appointmentId);
}
