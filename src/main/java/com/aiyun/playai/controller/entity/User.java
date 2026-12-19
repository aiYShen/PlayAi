package com.aiyun.playai.controller.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import lombok.Data;
import org.springframework.ai.tool.annotation.ToolParam;

/** User class. */
@Data
@TableName(value = "user", autoResultMap = true)
public class User {

  /**
   * 主键，数据库自动生成
   */
  @JsonProperty("id")
  @ToolParam(description = "用户主键 ID，必须为正整数", required = true)
  @TableId(type = IdType.INPUT)
  private Long id;

  /**
   * 姓名
   */
  @JsonProperty("name")
  @ToolParam(description = "用户姓名", required = true)
  private String name;

  /**
   * 身份证号码
   */
  @JsonProperty("cardNum")
  @ToolParam(description = "用户证件号码", required = true)
  private String cardNum;

  /**
   * 性别
   */
  @JsonProperty("sex")
  @ToolParam(description = "用户性别", required = true)
  private String sex;

  /**
   * 年龄
   */
  @JsonProperty("age")
  @ToolParam(description = "用户年龄", required = true)
  private Integer age;

  /**
   * 地址
   */
  @JsonProperty("address")
  @ToolParam(description = "用户地址", required = true)
  private String address;

  /**
   * 出生日期
   */
  @JsonProperty("birthday")
  @ToolParam(description = "用户生日", required = true)
  private LocalDate birthday;

  /**
   * 手机号码
   */
  @JsonProperty("phone")
  @ToolParam(description = "用户电话", required = true)
  private String phone;

  /**
   * 电子邮箱
   */
  @JsonProperty("email")
  @ToolParam(description = "用户电子邮箱", required = true)
  private String email;

  /**
   * 关键词
   */
  @JsonProperty("keywords")
  @ToolParam(description = "用户特征关键字", required = true)
  private String keywords;

  /**
   * 个人资料，PostgreSQL JSONB
   */
  @JsonProperty("profile")
  @ToolParam(description = "用户JSON描述", required = true)
  private String profile;

  /**
   * 创建时间，PostgreSQL TIMESTAMPTZ
   */
  @JsonProperty("createTime")
  @ToolParam(description = "用户信息创建时间", required = true)
  private OffsetDateTime createTime;
}
