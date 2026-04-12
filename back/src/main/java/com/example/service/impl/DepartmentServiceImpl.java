package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Department;
import com.example.mapper.DepartmentMapper;
import com.example.service.DepartmentService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

  @Autowired
  DepartmentMapper mapper;

  @Override
  public Department get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public Page<Department> list(int page, int size, String keyword) {
    LambdaQueryWrapper<Department> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(Department::getName, keyword).or()
          .or().like(Department::getDescription, keyword).or()
          .like(Department::getDescription, keyword);
    }
    return mapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  public void add(Department o) {
    mapper.insert(o);
  }

  @Override
  public void update(Department o) {
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    mapper.deleteById(id);
  }
}
