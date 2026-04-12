package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.entity.Schedule;
import com.example.service.ScheduleService;
import com.example.vo.ScheduleVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Schedule")
@RequestMapping("/schedule")
public class ScheduleController {

  @Autowired
  ScheduleService scheduleService;

  @GetMapping("/list")
  public R<Page<ScheduleVo>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<ScheduleVo> list = scheduleService.list(page, size, keyword);
    return R.success(list);
  }

  @GetMapping("/listByDoctor")
  public R<Page<ScheduleVo>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword,
      @RequestParam Long doctorId) {
    Page<ScheduleVo> list = scheduleService.list(page, size, keyword,doctorId);
    return R.success(list);
  }


  @PostMapping("/add")
  public R<String> add(@RequestBody Schedule o) {
    try {
      scheduleService.add(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody Schedule o) {
    try {
      scheduleService.update(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      scheduleService.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<Schedule> get(
      @RequestParam(required = false, defaultValue = "0") Long id) {
    if (id != 0) {
      return R.success(scheduleService.get(id));
    }
    return R.error("查询失败");
  }
}
