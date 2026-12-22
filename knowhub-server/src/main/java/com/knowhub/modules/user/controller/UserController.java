package com.knowhub.modules.user.controller;

import com.knowhub.common.result.Result;
import com.knowhub.modules.user.dto.RegisterUserDTO;
import com.knowhub.modules.user.service.UserService;
import com.knowhub.modules.user.vo.UserVO;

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
}