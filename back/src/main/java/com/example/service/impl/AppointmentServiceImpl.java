package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Appointment;
import com.example.mapper.AppointmentMapper;
import com.example.mapper.AppointmentVoMapper;
import com.example.service.AppointmentService;
import com.example.service.UserService;
import com.example.vo.AppointmentVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

  @Autowired
  AppointmentMapper mapper;

  @Autowired
  AppointmentVoMapper appointmentVoMapper;
  @Autowired
  UserService userService;

  @Override
  public Appointment get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public Page<AppointmentVo> list(int page, int size, String keyword) {
    LambdaQueryWrapper<AppointmentVo> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(AppointmentVo::getAppointmentNo, keyword).or()
          .or().like(AppointmentVo::getAppointmentDate, keyword).or()
          .or().like(AppointmentVo::getDiagnosis, keyword).or()
          .or().like(AppointmentVo::getDoctorName, keyword).or()
          .or().like(AppointmentVo::getDoctorPhone, keyword).or()
          .or().like(AppointmentVo::getPatientIdCard, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPrescription, keyword).or()
          .or().like(AppointmentVo::getStatus, keyword).or()
          .or().like(AppointmentVo::getTimeSlot, keyword).or()
          .like(AppointmentVo::getSymptoms, keyword);
    }
    return appointmentVoMapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  @Transactional
  public void add(Appointment o) {
    mapper.insert(o);
  }

  @Override
  public void update(Appointment o) {
    Appointment patient = get(o.getId());
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    mapper.deleteById(id);
  }

  @Override
  public Page<AppointmentVo> listByDoctor(int page, int size, String keyword, Long doctorId) {
    LambdaQueryWrapper<AppointmentVo> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(AppointmentVo::getDoctorId,doctorId);
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(AppointmentVo::getAppointmentNo, keyword).or()
          .or().like(AppointmentVo::getAppointmentDate, keyword).or()
          .or().like(AppointmentVo::getDiagnosis, keyword).or()
          .or().like(AppointmentVo::getDoctorName, keyword).or()
          .or().like(AppointmentVo::getDoctorPhone, keyword).or()
          .or().like(AppointmentVo::getPatientIdCard, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPrescription, keyword).or()
          .or().like(AppointmentVo::getStatus, keyword).or()
          .or().like(AppointmentVo::getTimeSlot, keyword).or()
          .like(AppointmentVo::getSymptoms, keyword);
    }
    return appointmentVoMapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  public Page<AppointmentVo> listByPatient(int page, int size, String keyword, Long patientId) {
    LambdaQueryWrapper<AppointmentVo> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(AppointmentVo::getPatientId,patientId);
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(AppointmentVo::getAppointmentNo, keyword).or()
          .or().like(AppointmentVo::getAppointmentDate, keyword).or()
          .or().like(AppointmentVo::getDiagnosis, keyword).or()
          .or().like(AppointmentVo::getDoctorName, keyword).or()
          .or().like(AppointmentVo::getDoctorPhone, keyword).or()
          .or().like(AppointmentVo::getPatientIdCard, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPatientName, keyword).or()
          .or().like(AppointmentVo::getPrescription, keyword).or()
          .or().like(AppointmentVo::getStatus, keyword).or()
          .or().like(AppointmentVo::getTimeSlot, keyword).or()
          .like(AppointmentVo::getSymptoms, keyword);
    }
    return appointmentVoMapper.selectPage(new Page<>(page, size), wrapper);
  }
}
