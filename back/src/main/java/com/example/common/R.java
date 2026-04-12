package com.example.common;

public class R<T> {
  private int code;
  private String msg;
  private T data;

  // 成功状态码
  public static final int SUCCESS_CODE = 200;
  // 失败状态码
  public static final int ERROR_CODE = 500;

  // 无参构造函数
  public R() {}

  // 全参构造函数
  public R(int code, String message, T data) {
    this.code = code;
    this.msg = message;
    this.data = data;
  }

  // 静态方法，成功返回
  public static <T> R<T> success(T data) {
    return new R<>(SUCCESS_CODE, "成功", data);
  }

  public static <T> R<T> success(String message) {
    return new R<>(SUCCESS_CODE, message, null);
  }

  // 静态方法，失败返回
  public static <T> R<T> error(String message) {
    return new R<>(ERROR_CODE, message, null);
  }

  // Getter和Setter方法
  public int getCode() {
    return code;
  }

  public void setCode(int code) {
    this.code = code;
  }

  public String getMessage() {
    return msg;
  }

  public void setMessage(String message) {
    this.msg = message;
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  @Override
  public String toString() {
    return "R{" +
        "code=" + code +
        ", message='" + msg + '\'' +
        ", data=" + data +
        '}';
  }
}