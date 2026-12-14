package com.aiyun.playai.controller.serviceImpl;

import com.aiyun.playai.controller.entity.User;
import com.aiyun.playai.controller.mapper.UserMapper;
import com.aiyun.playai.controller.service.UserService;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import java.util.List;
import org.apache.ibatis.executor.BatchResult;
import org.springframework.stereotype.Service;

/** 业务实现层 UserServiceImpl class. */
@Service
@DS("pgsql")
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

  @DS("clickhouse")
  public List<User> queryAllCk() {
    return queryAll();
  }

  public List<User> queryAllPg() {
    return queryAll();
  }

  @DS("clickhouse")
  public List<User> queryCk(User u) {
    return baseMapper.queryByWhere(u);
  }

  public List<User> queryPg(User u) {
    return baseMapper.queryByWhere(u);
  }

  @DS("clickhouse")
  public int insertCk(List<User> users) {
    List<BatchResult> insert = baseMapper.insert(users);
    return insert.size();
  }

  public int insertPg(List<User> users) {
    List<BatchResult> insert = baseMapper.insert(users);
    return insert.size();
  }

  @DS("clickhouse")
  public int updateCk(User u) {
    return baseMapper.updateById(u);
  }

  public int updatePg(User u) {
    return baseMapper.updateById(u);
  }

  @DS("clickhouse")
  public int deleteCk(User u) {
    return baseMapper.deleteById(u);
  }

  public int deletePg(User u) {
    return baseMapper.deleteById(u);
  }
}
