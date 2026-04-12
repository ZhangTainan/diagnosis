package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Doctor {
  @TableId(type = IdType.AUTO)
  private Long id;
  private String phone;
  private String name;
  private String gender;
  private Long departmentId;
  private String title;
  private String specialty;
  private String introduction;
  private String workExperience;
  private Date createTime;
  private Date updateTime;
}