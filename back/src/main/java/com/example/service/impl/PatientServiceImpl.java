package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Appointment;
import com.example.entity.Patient;
import com.example.entity.Schedule;
import com.example.entity.User;
import com.example.mapper.AppointmentMapper;
import com.example.mapper.PatientMapper;
import com.example.service.AppointmentService;
import com.example.service.PatientService;
import com.example.service.ScheduleService;
import com.example.service.UserService;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientServiceImpl implements PatientService {

  @Autowired
  PatientMapper mapper;
  @Autowired
  UserService userService;
  @Autowired
  ScheduleService scheduleService;
  @Autowired
  AppointmentService appointmentService;

  @Autowired
  AppointmentMapper appointmentMapper;


  @Override
  public Patient get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public Patient get(String phone) {
    LambdaQueryWrapper<Patient> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(Patient::getPhone, phone);
    return mapper.selectOne(wrapper);
  }

  @Override
  public Page<Patient> list(int page, int size, String keyword) {
    LambdaQueryWrapper<Patient> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(Patient::getName, keyword).or()
          .or().like(Patient::getIdCard, keyword).or()
          .or().like(Patient::getName, keyword).or()
          .or().like(Patient::getPhone, keyword).or()
          .or().like(Patient::getAllergyHistory, keyword).or()
          .or().like(Patient::getMedicalHistory, keyword).or()
          .like(Patient::getAddress, keyword);
    }
    return mapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  @Transactional
  public void add(Patient o) {
    String username = o.getPhone();
    String password = username.substring(5);
    User user = new User();
    user.setUsername(username);
    user.setPassword(password);
    user.setRole("patient");
    userService.add(user);
    mapper.insert(o);
  }

  @Override
  public void update(Patient o) {
    Patient patient = get(o.getId());
    User user = userService.get(patient.getPhone());
    user.setUsername(o.getPhone());
    userService.update(user);
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    Patient patient = get(id);
    User user = userService.get(patient.getPhone());
    userService.delete(user.getId());
    mapper.deleteById(id);
  }

  @Override
  @Transactional
  public void registration(Long patientId, Long scheduleId) {

    Schedule schedule = scheduleService.get(scheduleId);
    schedule.setAvailableAppointments(schedule.getAvailableAppointments() - 1);
    scheduleService.update(schedule);

    // 先查一下挂号表有没有记录，如果有且状态是已取消，那么直接把状态改成待就诊
    LambdaQueryWrapper<Appointment> wrapper = new LambdaQueryWrapper<>();
    wrapper
        .eq(Appointment::getPatientId, patientId)
        .eq(Appointment::getScheduleId, scheduleId);
    Appointment appointment = appointmentMapper.selectOne(wrapper);
    if (appointment != null && appointment.getStatus().equals("已取消")) {
      appointment.setStatus("待就诊");
      appointmentMapper.updateById(appointment);
      return;
    } else {
      appointment = new Appointment();
      appointment.setPatientId(patientId);
      appointment.setScheduleId(scheduleId);
      appointment.setAppointmentDate(schedule.getWorkDate());
      appointment.setAppointmentNo(UUID.randomUUID().toString());
      appointment.setDoctorId(schedule.getDoctorId());
      appointment.setTimeSlot(schedule.getTimeSlot());
      appointment.setStatus("待就诊");
      appointmentService.add(appointment);
    }

    // 其余信息由医生设置
  }

  @Override
  public void cancelRegistration(Long appointmentId) {

    Appointment appointment = appointmentService.get(appointmentId);
    // 如果不是待就诊则无法取消
    if (!appointment.getStatus().equals("待就诊")) {
      throw new RuntimeException("当前状态是["+appointment.getStatus()+"]无法取消");
    }
    Long scheduleId = appointment.getScheduleId();
    Schedule schedule = scheduleService.get(scheduleId);
    schedule.setAvailableAppointments(schedule.getAvailableAppointments() - 1);
    scheduleService.update(schedule);
    appointment.setStatus("已取消");
    appointmentService.update(appointment);

  }
}
