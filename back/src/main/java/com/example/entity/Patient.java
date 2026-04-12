package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Patient {
  @TableId(type = IdType.AUTO)
  private Long id;
  private String idCard;
  private String phone;
  private String name;
  private String gender;
  private String age;
  private String address;
  private String medicalHistory;
  private String allergyHistory;
  private Date createTime;
  private Date updateTime;
}