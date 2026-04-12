package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.entity.Department;
import com.example.service.DepartmentService;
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
@Tag(name = "Department")
@RequestMapping("/department")
public class DepartmentController {

  @Autowired
  DepartmentService departmentService;

  @GetMapping("/list")
  public R<Page<Department>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<Department> list = departmentService.list(page, size, keyword);

    return R.success(list);
  }



  @PostMapping("/add")
  public R<String> add(@RequestBody Department o) {
    try {
      departmentService.add(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody Department o) {
    try {
      departmentService.update(o);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      departmentService.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<Department> get(
      @RequestParam(required = false, defaultValue = "0") Long id) {
    if (id!=0){
      return R.success(departmentService.get(id));
    }
    return R.error("查询失败");
  }
}
