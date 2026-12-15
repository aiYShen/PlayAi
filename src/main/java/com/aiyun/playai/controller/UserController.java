package com.aiyun.playai.controller;

import com.aiyun.playai.controller.entity.User;
import com.aiyun.playai.controller.serviceImpl.UserServiceImpl;
import java.util.List;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** User class. */
@RestController
@RequestMapping("/user")
public class UserController {

  @Autowired
  private UserServiceImpl userServiceImpl;

  @GetMapping("/queryAllPg")
  @McpTool(
      name = "get_pg_user_info",
      description = "查询PG数据库全部用户信息"
  )
  public List<User> queryAllPg(){
    return userServiceImpl.queryAllPg();
  }

  @GetMapping("/queryAllCk")
  @McpTool(
      name = "get_ck_user_info",
      description = "查询CK数据库全部用户信息"
  )
  public List<User> queryCk(){
    return userServiceImpl.queryAllCk();
  }

  @PostMapping("/queryPg")
  @McpTool(
      name = "get_pg_user_info_by_where",
      description = "根据条件查询PG数据库用户信息"
  )
  public List<User> queryPg(@RequestBody User u){
    return userServiceImpl.queryPg(u);
  }

  @PostMapping("/queryCk")
  @McpTool(
      name = "get_ck_user_info_by_where",
      description = "根据条件查询CK数据库用户信息"
  )
  public List<User> queryCk(@RequestBody User u){
    return userServiceImpl.queryCk(u);
  }

  @PostMapping("/insertPg")
  @McpTool(
      name = "user_info_insert_pg",
      description = "用户信息插入PG数据库"
  )
  public String insertPg(@RequestBody List<User> users){
    return "成功插入PG: " + userServiceImpl.insertPg(users) + "条用户信息";
  }

  @PostMapping("/insertCk")
  @McpTool(
      name = "user_info_insert_ck",
      description = "用户信息插入CK数据库"
  )
  public String insertCk(@RequestBody List<User> users){
    return "成功插入CK: " + userServiceImpl.insertCk(users) + "条用户信息";
  }

  @PostMapping("/updatePg")
  @McpTool(
      name = "pg_user_info_update",
      description = "更新PG数据库用户信息"
  )
  public String updatePg(@RequestBody @Validated User u){
    return "更新PG: " + userServiceImpl.updatePg(u);
  }

  @PostMapping("/updateCk")
  @McpTool(
      name = "ck_user_info_update",
      description = "更新CK数据库用户信息"
  )
  public String updateCk(@RequestBody @Validated User u){
    return "更新CK: " + userServiceImpl.updateCk(u);
  }

  @PostMapping("/deletePg")
  @McpTool(
      name = "pg_user_info_delete",
      description = "删除PG数据库用户信息"
  )
  public String deletePg(@RequestBody @Validated User u){
    return "删除PG: " + userServiceImpl.deletePg(u);
  }

  @PostMapping("/deleteCk")
  @McpTool(
      name = "ck_user_info_delete",
      description = "删除CK数据库用户信息"
  )
  public String deleteCk(@RequestBody @Validated User u){
    return "删除CK: " + userServiceImpl.deleteCk(u);
  }
}
