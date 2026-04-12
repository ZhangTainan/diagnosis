package com.example.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.User;


public interface UserService {
  User get(Long id);
  User get(String username);
  User get(String username,String password);
  Page<User> list(int page,int size,String keyword);
  void add(User user);
  void update(User user);
  void delete(Long id);
}
