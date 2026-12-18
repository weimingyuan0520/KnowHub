package com.knowhub;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.knowhub.modules.**.mapper")
public class KnowhubServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(KnowhubServerApplication.class, args);
	}

}
