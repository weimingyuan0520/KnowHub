package com.knowhub.modules.user.service;

import com.knowhub.modules.user.mapper.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    /**
     * 查询用户数量
     */
    public Long countUsers() {
        return userMapper.selectCount(null);
    }
}
