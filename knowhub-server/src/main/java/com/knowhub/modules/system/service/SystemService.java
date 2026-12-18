package com.knowhub.modules.system.service;

import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Map;
@Service
public class SystemService {
    private final Clock clock;

    public SystemService(Clock clock) {
        this.clock = clock;
    }
    public Map<String, Object> ping() {
        //.of为快速创建Map对象
        return Map.of(
                "application", "KnowHub",
                "status", "UP",
                "message", "KnowHub 后端服务运行正常",
                "time", LocalDateTime.now(clock).toString()
        );
    }
    public Map<String, Object> info() {

        return Map.of(
                "application", "KnowHub",
                "version", "1.0.0",
                "author" , "魏鸣远"
        );
    }
}
