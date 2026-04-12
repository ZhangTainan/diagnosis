package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Medicine;
import com.example.mapper.MedicineMapper;
import com.example.service.MedicineService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MedicineServiceImpl implements MedicineService {

  @Autowired
  MedicineMapper mapper;

  @Override
  public Medicine get(Long id) {
    return mapper.selectById(id);
  }

  @Override
  public Page<Medicine> list(int page, int size, String keyword) {
    LambdaQueryWrapper<Medicine> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(Medicine::getName, keyword).or()
          .or().like(Medicine::getSpecification, keyword).or()
          .like(Medicine::getDescription, keyword);
    }
    return mapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  public void add(Medicine o) {
    mapper.insert(o);
  }

  @Override
  public void update(Medicine o) {
    mapper.updateById(o);
  }

  @Override
  public void delete(Long id) {
    mapper.deleteById(id);
  }
}
