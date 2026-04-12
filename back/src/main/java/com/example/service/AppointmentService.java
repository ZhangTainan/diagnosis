package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Appointment;
import com.example.vo.AppointmentVo;


public interface AppointmentService {
  Appointment get(Long id);
  Page<AppointmentVo> list(int page,int size,String keyword);
  void add(Appointment o);
  void update(Appointment o);
  void delete(Long id);
  Page<AppointmentVo> listByDoctor(int page,int size,String keyword,Long doctorId);
  Page<AppointmentVo> listByPatient(int page,int size,String keyword,Long patientId);
}
