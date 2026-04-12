package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class Medicine {
  @TableId(type = IdType.AUTO)
  private Long id;
  private String name;
  private String specification;
  private String unit;
  private BigDecimal price;
  private Integer stock;
  private String description;
  private Date createTime;
  private Date updateTime;
}