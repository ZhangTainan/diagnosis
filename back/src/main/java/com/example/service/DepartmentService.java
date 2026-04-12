package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Department;


public interface DepartmentService {
  Department get(Long id);
  Page<Department> list(int page,int size,String keyword);
  void add(Department o);
  void update(Department o);
  void delete(Long id);
}
