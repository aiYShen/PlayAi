package com.aiyun.playai.controller;

import com.aiyun.playai.controller.entity.User;
import com.aiyun.playai.controller.serviceImpl.UserServiceImpl;
import java.util.List;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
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
  public List<User> queryAllCk(){
    return userServiceImpl.queryAllCk();
  }
}
