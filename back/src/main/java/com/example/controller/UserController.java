package com.example.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.R;
import com.example.entity.User;
import com.example.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "User")
@RequestMapping("/user")
public class UserController {

  @Autowired
  UserService userService;

  @GetMapping("/list")
  public R<Page<User>> list(
      @RequestParam(defaultValue = "1") int page,
      @RequestParam(defaultValue = "10") int size,
      @RequestParam(required = false) String keyword) {
    Page<User> list = userService.list(page, size, keyword);

    return R.success(list);
  }

  @PostMapping(value = "/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
  public R<User> login(
      @RequestParam(required = true) String username,
      @RequestParam(required = true) String password) {
    User user = userService.get(username, password);
    if (user != null) {
      return R.success(user);
    } else {
      return R.error("用户名或密码错误");
    }
  }

  @PostMapping("/add")
  public R<String> add(@RequestBody User user) {
    try {
      userService.add(user);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败！");
    }
  }

  @PatchMapping("/update")
  public R<Object> update(@RequestBody User user) {
    try {
      userService.update(user);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @DeleteMapping("/delete")
  public R<Object> delete(Long id) {
    try {
      userService.delete(id);
      return R.success("OK");
    } catch (Exception e) {
      return R.error("操作失败");
    }
  }

  @GetMapping("/get")
  public R<User> get(
      @RequestParam(required = false, defaultValue = "0") Long id,
      @RequestParam(required = false, defaultValue = "") String username) {
    if (id!=0){
      User user = userService.get(id);
      return R.success(user);
    }
    if (StringUtils.isNotBlank(username)){
      User user = userService.get(id);
      return R.success(user);
    }
    return R.error("查询失败");
  }
}
