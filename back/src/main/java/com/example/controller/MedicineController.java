package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.entity.Medicine;
import com.example.service.MedicineService;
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
@Tag(name = "Medicine")
@RequestMapping("/medicine")
public class MedicineController {

  @Autowired
  MedicineService service;

  @GetMapping("/list")
  public R<Page<Medicine>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<Medicine> list = service.list(page, size, keyword);

    return R.success(list);
  }



  @PostMapping("/add")
  public R<String> add(@RequestBody Medicine o) {
    try {
      service.add(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody Medicine o) {
    try {
      service.update(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      service.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<Medicine> get(
      @RequestParam(required = false, defaultValue = "0") Long id) {
    if (id!=0){
      return R.success(service.get(id));
    }
    return R.error("查询失败");
  }
}
