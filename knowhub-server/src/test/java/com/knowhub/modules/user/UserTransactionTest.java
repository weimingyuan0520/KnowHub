package com.knowhub.modules.user;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.knowhub.modules.user.entity.User;
import com.knowhub.modules.user.mapper.UserMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Import(UserTransactionTest.TransactionTestConfig.class)
class UserTransactionTest {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private TransactionDemoService transactionDemoService;

    @Test
    void testTransactionRollback() {

        String username = "tx_" + UUID.randomUUID();

        assertThrows(
                IllegalStateException.class,
                () -> transactionDemoService.createAndFail(username)
        );

        Long count = userMapper.selectCount(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUsername, username)
        );

        assertEquals(0L, count);

        System.out.println("事务回滚验证成功");
    }

    @TestConfiguration(proxyBeanMethods = false)
    static class TransactionTestConfig {

        @Bean
        TransactionDemoService transactionDemoService(
                UserMapper userMapper
        ) {
            return new TransactionDemoService(userMapper);
        }
    }

    static class TransactionDemoService {

        private final UserMapper userMapper;

        TransactionDemoService(UserMapper userMapper) {
            this.userMapper = userMapper;
        }

        @Transactional(rollbackFor = Exception.class)
        public void createAndFail(String username) {

            User user = new User();

            user.setUsername(username);
            user.setPassword("TEST_ONLY_NOT_A_REAL_PASSWORD");
            user.setRole("USER");
            user.setStatus(1);
            user.setDeleted(0);

            userMapper.insert(user);

            throw new IllegalStateException("模拟业务异常");
        }
    }
}