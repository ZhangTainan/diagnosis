package com.example.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import java.util.Date;

@Data
public class Appointment {
  @TableId(type = IdType.AUTO)
  private Long id;
  private Long patientId;
  private Long doctorId;
  private Long scheduleId;
  private String appointmentNo;
  private Date appointmentDate;
  private String timeSlot;
  private String status;
  private String symptoms;
  private String diagnosis;
  private String prescription;
  private Date createTime;
  private Date updateTime;
}