package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import com.example.service.UserService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

  @Autowired
  UserMapper userMapper;

  @Override
  public User get(Long id) {
    return userMapper.selectById(id);
  }

  @Override
  public User get(String username) {
    LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(User::getUsername, username);
    return userMapper.selectOne(wrapper);
  }

  @Override
  public User get(String username, String password) {
    LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(User::getUsername, username).eq(User::getPassword, password);
    return userMapper.selectOne(wrapper);
  }

  @Override
  public Page<User> list(int page, int size, String keyword) {
    LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
    if (StringUtils.isNotBlank(keyword)) {
      wrapper.like(User::getUsername, keyword).or()
          .like(User::getRole, keyword);
    }
    return userMapper.selectPage(new Page<>(page, size), wrapper);
  }

  @Override
  public void add(User user) {
    userMapper.insert(user);
  }

  @Override
  public void update(User user) {
    userMapper.updateById(user);
  }

  @Override
  public void delete(Long id) {
    userMapper.deleteById(id);
  }
}
