package com.aiyun.playai.controller;

import com.aiyun.playai.controller.entity.User;
import com.aiyun.playai.controller.serviceImpl.UserServiceImpl;
import java.util.List;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.beans.factory.annotation.Autowired;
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
}
