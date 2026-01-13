package org.hzero.swagger;

import org.hzero.autoconfigure.swagger.EnableHZeroSwagger;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableHZeroSwagger
@EnableDiscoveryClient
@SpringBootApplication
@MapperScan({
        "org.hzero.**.mapper"
})
public class HandswaggerApplication {
    
        public static void main(String[] args) {
            SpringApplication.run(HandswaggerApplication.class, args);
        }

}