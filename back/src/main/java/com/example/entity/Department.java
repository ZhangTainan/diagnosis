package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Department {
  @TableId(type = IdType.AUTO)
  private Long id;
  private String name;
  private String description;
  private Date createTime;
  private Date updateTime;
}