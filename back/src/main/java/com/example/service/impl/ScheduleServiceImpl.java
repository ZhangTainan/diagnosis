package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Schedule;
import com.example.mapper.ScheduleMapper;
import com.example.mapper.ScheduleVoMapper;
import com.example.service.ScheduleService;
import com.example.vo.ScheduleVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ScheduleServiceImpl implements ScheduleService {

  @Autowired
  ScheduleMapper mapper;

  @Autowired
  ScheduleVoMapper scheduleVoMapper;

  @Override
  public Schedule get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public Page<ScheduleVo> list(int page, int size, String keyword) {
    LambdaQueryWrapper<ScheduleVo> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(ScheduleVo::getDoctorName, keyword).or()
          .like(ScheduleVo::getWorkDate, keyword).or()
          .like(ScheduleVo::getTimeSlot, keyword);
    }
    return scheduleVoMapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  public void add(Schedule o) {
    mapper.insert(o);
  }

  @Override
  public void update(Schedule o) {
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    mapper.deleteById(id);
  }

  @Override
  public Page<ScheduleVo> list(int page, int size, String keyword, Long doctorId) {
    LambdaQueryWrapper<ScheduleVo> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(ScheduleVo::getDoctorId,doctorId);
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(ScheduleVo::getDoctorName, keyword).or()
          .like(ScheduleVo::getWorkDate, keyword).or()
          .like(ScheduleVo::getTimeSlot, keyword);
    }
    return scheduleVoMapper.selectPage(new Page<>(page, size), wrapper);
  }
}
