package com.aiyun.playai.controller.mapper;

import com.aiyun.playai.controller.entity.User;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;

/** 数据访问层 UserMapper class. */
@Mapper
public interface UserMapper extends BaseMapper<User> {

  default List<User> queryByWhere(User u) {
    QueryWrapper<User> queryWrapper = new QueryWrapper<>();
    queryWrapper.setEntity(u);
    return selectList(queryWrapper);
  }
  
}
