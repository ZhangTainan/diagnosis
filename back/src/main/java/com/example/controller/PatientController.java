package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.dto.request.Registration;
import com.example.entity.Patient;
import com.example.service.PatientService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Patient")
@RequestMapping("/patient")
public class PatientController {

  @Autowired
  PatientService patientService;

  @GetMapping("/list")
  public R<Page<Patient>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<Patient> list = patientService.list(page, size, keyword);

    return R.success(list);
  }


  @PostMapping("/add")
  public R<String> add(@RequestBody Patient o) {
    try {
      patientService.add(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody Patient o) {
    try {
      patientService.update(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      patientService.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<Patient> get(
      @RequestParam(required = false, defaultValue = "0") Long id) {
    if (id != 0) {
      return R.success(patientService.get(id));
    }
    return R.error("查询失败");
  }

  @GetMapping("/getByPhone")
  public R<Patient> get(
      @RequestParam(required =true, defaultValue = "") String phone) {
      return R.success(patientService.get(phone));
  }
  @PostMapping("/registration")
  public R<String> registration(@RequestBody Registration registration) {
    try {
      patientService.registration(registration.getPatientId(), registration.getScheduleId());
      return R.success("OK");
    } catch (DuplicateKeyException e) {
      return R.error("请勿重复预约");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/cancelRegistration")
  public R<String> cancelRegistration(
      @RequestParam Long appointmentId) {
    try {
      patientService.cancelRegistration(appointmentId);
      return R.success("OK");
    }
    catch (RuntimeException e){
      return R.error(e.getMessage());
    }
    catch (Exception e) {
      return R.error("未知异常");
    }
  }

}
