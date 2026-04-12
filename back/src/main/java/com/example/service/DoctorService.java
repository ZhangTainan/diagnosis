package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Appointment;
import com.example.entity.Doctor;
import com.example.vo.DoctorVo;


public interface DoctorService {
  Doctor get(Long id);
  DoctorVo get(String phone);
  Page<DoctorVo> list(int page,int size,String keyword);
  void add(Doctor o);
  void update(Doctor o);
  void delete(Long id);

//  void diagnose(Appointment appointment);
}
