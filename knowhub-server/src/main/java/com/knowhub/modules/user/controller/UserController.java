package com.knowhub.modules.user.controller;

import com.knowhub.common.result.Result;
import com.knowhub.modules.user.dto.RegisterUserDTO;
import com.knowhub.modules.user.service.UserService;
import com.knowhub.modules.user.vo.UserVO;
import com.knowhub.common.result.PageResult;
import com.knowhub.modules.user.dto.UserQueryDTO;
import com.knowhub.modules.user.dto.UpdateUserDTO;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result<UserVO> register(
            @Valid @RequestBody RegisterUserDTO dto
    ) {
        return Result.success(
                userService.register(dto)
        );
    }

    /**
     * 根据 ID 查询用户
     */
    @GetMapping("/{id}")
    public Result<UserVO> getById(
            @PathVariable("id") Long id
    ) {

        return Result.success(
                userService.getById(id)
        );
    }

    /**
     * 分页查询用户
     */
    @GetMapping
    public Result<PageResult<UserVO>> pageUsers(
            @Valid @ModelAttribute UserQueryDTO dto
    ) {

        return Result.success(
                userService.pageUsers(dto)
        );
    }

    /**
     * 修改用户基本资料
     */
    @PatchMapping("/{id}")
    public Result<UserVO> updateProfile(
            @PathVariable("id") Long id,
            @Valid @RequestBody UpdateUserDTO dto
    ) {

        return Result.success(
                userService.updateProfile(id, dto)
        );
    }
}