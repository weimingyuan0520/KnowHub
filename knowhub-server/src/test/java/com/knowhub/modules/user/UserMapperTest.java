package com.knowhub.modules.user;

import com.knowhub.modules.user.mapper.UserMapper;
import com.knowhub.modules.user.service.UserService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserService userService;

    @Test
    void testCountUsers() {

        Long count = userMapper.selectCount(null);

        assertNotNull(count);
        assertTrue(count >= 0);

        System.out.println("Mapper 查询用户数量：" + count);
    }

    @Test
    void testUserService() {

        Long count = userService.countUsers();

        assertNotNull(count);
        assertTrue(count >= 0);

        System.out.println("Service 查询用户数量：" + count);
    }
}
