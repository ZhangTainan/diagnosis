package com.example.vo;

import java.util.Date;
import lombok.Data;

@Data
public class ScheduleVo {
  private Long id;
  private Long doctorId;
  private String doctorName;
  private String departmentName;
  private Date workDate;
  private String timeSlot;
  private Integer maxAppointments;
  private Integer availableAppointments;
  private Date createTime;
  private Date updateTime;
}
