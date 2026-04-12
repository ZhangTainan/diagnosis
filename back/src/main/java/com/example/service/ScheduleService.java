package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Schedule;
import com.example.vo.ScheduleVo;


public interface ScheduleService {
  Schedule get(Long id);
  Page<ScheduleVo> list(int page,int size,String keyword);
  void add(Schedule o);
  void update(Schedule o);
  void delete(Long id);

  Page<ScheduleVo> list(int page,int size,String keyword,Long doctorId);
}
