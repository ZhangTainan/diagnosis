package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Schedule {
  @TableId(type = IdType.AUTO)
  private Long id;
  private Long doctorId;
  private Date workDate;
  private String timeSlot;
  private Integer maxAppointments;
  private Integer availableAppointments;
  private Date createTime;
  private Date updateTime;
}