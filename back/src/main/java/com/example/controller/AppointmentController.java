package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.entity.Appointment;
import com.example.service.AppointmentService;
import com.example.vo.AppointmentVo;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Appointment")
@RequestMapping("/appointment")
public class AppointmentController {

  @Autowired
  AppointmentService appointmentService;

  @GetMapping("/list")
  public R<Page<AppointmentVo>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<AppointmentVo> list = appointmentService.list(page, size, keyword);

    return R.success(list);
  }

  @GetMapping("/listByDoctor")
  public R<Page<AppointmentVo>> listByDoctor(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword,
      @RequestParam Long doctorId) {
    Page<AppointmentVo> list = appointmentService.listByDoctor(page, size, keyword,doctorId);

    return R.success(list);
  }

  @GetMapping("/listByPatient")
  public R<Page<AppointmentVo>> listByPatient(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword,
      @RequestParam Long patientId) {
    Page<AppointmentVo> list = appointmentService.listByPatient(page, size, keyword,patientId);

    return R.success(list);
  }


  @PostMapping("/add")
  public R<String> add(@RequestBody Appointment o) {
    try {
      appointmentService.add(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody Appointment o) {
    try {
      appointmentService.update(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      appointmentService.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<Appointment> get(
      @RequestParam(required = false, defaultValue = "0") Long id) {
    if (id!=0){
      return R.success(appointmentService.get(id));
    }
    return R.error("查询失败");
  }
}
