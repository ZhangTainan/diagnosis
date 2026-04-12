package com.example.vo;

import java.util.Date;
import lombok.Data;

@Data
public class DoctorVo {
  private Long id;
  private String phone;
  private String name;
  private String gender;
  private Long departmentId;
  private String departmentName;
  private String departmentDescription;
  private String title;
  private String specialty;
  private String introduction;
  private String workExperience;
  private Date createTime;
  private Date updateTime;
}
