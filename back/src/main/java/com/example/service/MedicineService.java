package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.Medicine;


public interface MedicineService {
  Medicine get(Long id);
  Page<Medicine> list(int page,int size,String keyword);
  void add(Medicine o);
  void update(Medicine o);
  void delete(Long id);
}
