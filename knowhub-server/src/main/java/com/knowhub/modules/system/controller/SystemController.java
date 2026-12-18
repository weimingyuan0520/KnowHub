package com.knowhub.modules.system.controller;

import com.knowhub.common.result.Result;
import com.knowhub.modules.system.dto.EchoRequest;
import com.knowhub.modules.system.service.SystemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
public class SystemController {
    private final SystemService SystemService;

    public SystemController(SystemService systemService) {
        this.SystemService = systemService;
    }
    @GetMapping("/ping")
    public Result<Map<String,Object>> ping(){

        return Result.success(SystemService.ping());
    }

    @GetMapping("/info")
    public Result<Map<String,Object>> info(){
        return Result.success(SystemService.info());

    }
    @PostMapping("/echo")
    public Result<String> echo(
            /**
             * @RequestBody 将 HTTP 请求体中的 JSON 转换为 Java 对象。
             *
             * @Valid 触发对象中的参数校验。
             *
             * */
            @Valid @RequestBody EchoRequest request
    ) {
        return Result.success(request.content());
    }

}
