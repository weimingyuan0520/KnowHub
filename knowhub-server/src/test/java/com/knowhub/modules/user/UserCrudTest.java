package com.knowhub.modules.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.knowhub.modules.user.entity.User;
import com.knowhub.modules.user.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class UserCrudTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    void testInsert() {

        User user = new User();

        user.setUsername("test_" + UUID.randomUUID());
        user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
        user.setNickname("测试用户");
        user.setRole("USER");
        user.setStatus(1);
        user.setDeleted(0);

        int rows = userMapper.insert(user);

        assertEquals(1, rows);
        assertNotNull(user.getId());

        System.out.println("新增用户ID：" + user.getId());
    }

    @Test
    void testCrudLifecycle() {

        // 1. 新增
        User user = new User();

        user.setUsername("crud_" + UUID.randomUUID());
        user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
        user.setNickname("原始昵称");
        user.setRole("USER");
        user.setStatus(1);
        user.setDeleted(0);

        assertEquals(1, userMapper.insert(user));

        Long userId = user.getId();

        assertNotNull(userId);

        // 2. 查询
        User savedUser = userMapper.selectById(userId);

        assertNotNull(savedUser);
        assertEquals("原始昵称", savedUser.getNickname());

        // 3. 更新
        User updateUser = new User();

        updateUser.setId(userId);
        updateUser.setNickname("修改后的昵称");

        assertEquals(1, userMapper.updateById(updateUser));

        User updatedUser = userMapper.selectById(userId);

        assertEquals("修改后的昵称", updatedUser.getNickname());

        // 4. 删除
        assertEquals(1, userMapper.deleteById(userId));

        // 5. 验证逻辑删除
        User deletedUser = userMapper.selectById(userId);

        assertNull(deletedUser);
    }
    @Test
    void testLambdaQuery() {

        String username = "query_" + UUID.randomUUID();

        User user = new User();

        user.setUsername(username);
        user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
        user.setNickname("Java学习用户");
        user.setStatus(1);
        user.setRole("USER");
        user.setDeleted(0);

        userMapper.insert(user);

        LambdaQueryWrapper<User> wrapper =
                new LambdaQueryWrapper<>();

        wrapper.eq(User::getUsername, username)
                .eq(User::getStatus, 1)
                .like(User::getNickname, "Java");

        User result = userMapper.selectOne(wrapper);

        assertNotNull(result);
        assertEquals(user.getId(), result.getId());
    }
    @Test
    void testPagination() {

        String prefix = "page_" + UUID.randomUUID();

        // 插入 5 条测试记录
        for (int i = 0; i < 5; i++) {

            User user = new User();

            user.setUsername(prefix + "_" + i);
            user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
            user.setNickname("分页用户" + i);
            user.setRole("USER");
            user.setStatus(1);
            user.setDeleted(0);

            userMapper.insert(user);
        }

        // 当前页为 1，每页 2 条
        Page<User> page = new Page<>(1, 2);

        LambdaQueryWrapper<User> wrapper =
                new LambdaQueryWrapper<>();

        wrapper.likeRight(User::getUsername, prefix)
                .orderByDesc(User::getId);

        Page<User> result = userMapper.selectPage(page, wrapper);

        assertEquals(5L, result.getTotal());
        assertEquals(3L, result.getPages());
        assertEquals(2, result.getRecords().size());

        System.out.println("当前页：" + result.getCurrent());
        System.out.println("每页数量：" + result.getSize());
        System.out.println("总记录数：" + result.getTotal());
        System.out.println("总页数：" + result.getPages());
    }

    @Test
    void testAutoFill() {

        User user = new User();

        user.setUsername("fill_" + UUID.randomUUID());
        user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
        user.setRole("USER");
        user.setStatus(1);
        user.setDeleted(0);

        assertNull(user.getCreateTime());
        assertNull(user.getUpdateTime());

        userMapper.insert(user);

        assertNotNull(user.getCreateTime());
        assertNotNull(user.getUpdateTime());

        System.out.println(
                "创建时间：" + user.getCreateTime()
        );

        System.out.println(
                "更新时间：" + user.getUpdateTime()
        );

        User updateUser = new User();

        updateUser.setId(user.getId());
        updateUser.setNickname("自动填充测试");

        assertNull(updateUser.getUpdateTime());

        userMapper.updateById(updateUser);

        assertNotNull(updateUser.getUpdateTime());
    }
}
