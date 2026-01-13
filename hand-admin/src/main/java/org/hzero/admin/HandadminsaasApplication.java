package org.hzero.admin;

import org.hzero.autoconfigure.admin.EnableHZeroAdmin;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@EnableHZeroAdmin
@EnableDiscoveryClient
@SpringBootApplication
//@MapperScan(basePackages = "org.hzero.admin.infra.mapper")
public class HandadminsaasApplication {
    
        public static void main(String[] args) {
            SpringApplication.run(HandadminsaasApplication.class, args);
        }

}