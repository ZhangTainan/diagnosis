package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Appointment;
import com.example.entity.Doctor;
import com.example.entity.User;
import com.example.mapper.DoctorMapper;
import com.example.mapper.DoctorVoMapper;
import com.example.service.DoctorService;
import com.example.service.UserService;
import com.example.vo.DoctorVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorServiceImpl implements DoctorService {

  @Autowired
  DoctorMapper mapper;

  @Autowired
  DoctorVoMapper doctorVoMapper;
  @Autowired
  UserService userService;

  @Override
  public Doctor get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public DoctorVo get(String phone) {
    LambdaQueryWrapper<DoctorVo> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(DoctorVo::getPhone, phone);
    return doctorVoMapper.selectOne(wrapper);
  }

  @Override
  public Page<DoctorVo> list(int page, int size, String keyword) {
    LambdaQueryWrapper<DoctorVo> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(DoctorVo::getPhone, keyword).or()
          .or().like(DoctorVo::getName, keyword).or()
          .or().like(DoctorVo::getDepartmentName, keyword).or()
          .or().like(DoctorVo::getDepartmentDescription, keyword).or()
          .or().like(DoctorVo::getPhone, keyword).or()
          .or().like(DoctorVo::getSpecialty, keyword).or()
          .or().like(DoctorVo::getIntroduction, keyword).or()
          .like(DoctorVo::getTitle, keyword);
    }
    return doctorVoMapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  @Transactional
  public void add(Doctor o) {
    String username = o.getPhone();
    String password = username.substring(5);
    User user = new User();
    user.setUsername(username);
    user.setPassword(password);
    user.setRole("doctor");
    userService.add(user);
    mapper.insert(o);
  }

  @Override
  public void update(Doctor o) {
    Doctor doctor = get(o.getId());
    User user = userService.get(doctor.getPhone());
    user.setUsername(o.getPhone());
    userService.update(user);
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    Doctor patient = get(id);
    User user = userService.get(patient.getPhone());
    userService.delete(user.getId());
    mapper.deleteById(id);
  }


}
