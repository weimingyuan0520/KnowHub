package com.knowhub.modules.user.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.knowhub.common.exception.BusinessException;
import com.knowhub.modules.user.dto.RegisterUserDTO;
import com.knowhub.modules.user.entity.User;
import com.knowhub.modules.user.mapper.UserMapper;
import com.knowhub.modules.user.vo.UserVO;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.knowhub.common.result.PageResult;
import com.knowhub.modules.user.dto.UserQueryDTO;
import com.knowhub.modules.user.dto.UpdateUserDTO;
import org.springframework.util.StringUtils;
import java.nio.charset.StandardCharsets;

@Service
public class UserService {
    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserMapper userMapper,
            PasswordEncoder passwordEncoder
    ) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }
    /**
     * 查询用户数量
     */
    public Long countUsers() {
        return userMapper.selectCount(null);
    }

    /**
     * 用户注册
     */
    @Transactional(rollbackFor = Exception.class)
    public UserVO register(RegisterUserDTO dto) {

        // 1. 校验 BCrypt 密码字节长度
        if (dto.password()
                .getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BusinessException(
                    "密码不能超过72个UTF-8字节"
            );
        }

        // 2. 检查用户名是否存在
        Long count = userMapper.selectCount(
                new LambdaQueryWrapper<User>()
                        .eq(User::getUsername, dto.username())
        );

        if (count > 0) {
            throw new BusinessException("用户名已经存在");
        }

        // 3. 构建用户实体
        User user = new User();

        user.setUsername(dto.username());

        // 4. 对密码进行 BCrypt 哈希
        user.setPassword(
                passwordEncoder.encode(dto.password())
        );

        // 5. 设置昵称
        String nickname = dto.nickname();

        user.setNickname(
                nickname == null || nickname.isBlank()
                        ? dto.username()
                        : nickname.trim()
        );

        // 6. 设置默认用户属性
        user.setRole("USER");
        user.setStatus(1);
        user.setDeleted(0);

        // 7. 保存数据库
        try {
            userMapper.insert(user);
        } catch (DuplicateKeyException e) {
            throw new BusinessException("用户名已经存在");
        }

        // 8. 转换为响应对象
        return toUserVO(user);
    }

    /**
     * 将数据库实体转换为用户响应对象
     */
    private UserVO toUserVO(User user) {

        return new UserVO(
                user.getId(),
                user.getUsername(),
                user.getNickname(),
                user.getRole(),
                user.getStatus()
        );
    }

    /**
     * 根据 ID 查询用户信息
     */
    public UserVO getById(Long id) {

        User user = userMapper.selectById(id);

        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        return toUserVO(user);
    }
    /**
     * 分页查询用户
     */
    public PageResult<UserVO> pageUsers(UserQueryDTO dto) {

        // 1. 创建分页对象
        Page<User> page = new Page<>(
                dto.getCurrent(),
                dto.getSize()
        );

        // 2. 创建查询条件构造器
        LambdaQueryWrapper<User> wrapper =
                new LambdaQueryWrapper<>();

        // 3. 动态添加搜索条件
        if (StringUtils.hasText(dto.getKeyword())) {

            String keyword = dto.getKeyword().trim();

            wrapper.and(w -> w
                    .like(User::getUsername, keyword)
                    .or()
                    .like(User::getNickname, keyword)
            );
        }

        // 4. 按照用户 ID 倒序排列
        wrapper.orderByDesc(User::getId);

        // 5. 执行分页查询
        Page<User> result = userMapper.selectPage(
                page,
                wrapper
        );

        // 6. 转换为统一分页响应
        return PageResult.from(result, this::toUserVO);
    }
    /**
     * 修改用户基本资料
     */
    @Transactional(rollbackFor = Exception.class)
    public UserVO updateProfile(
            Long id,
            UpdateUserDTO dto
    ) {

        // 1. 查询用户是否存在
        User user = userMapper.selectById(id);

        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        // 2. 创建仅包含待更新字段的实体
        User updateUser = new User();

        updateUser.setId(id);
        updateUser.setNickname(dto.nickname().trim());

        // 3. 执行更新
        int rows = userMapper.updateById(updateUser);

        if (rows == 0) {
            throw new BusinessException("用户资料更新失败");
        }

        // 4. 查询更新后的完整用户信息
        return getById(id);
    }

}
