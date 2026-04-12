package com.example.vo;

import java.util.Date;
import lombok.Data;

@Data
public class AppointmentVo {
  private Long id;
  private Long doctorId;
  private String doctorPhone;
  private String doctorName;
  private String departmentName;
  private Long patientId;
  private String patientPhone;
  private String patientIdCard;
  private String patientName;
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
