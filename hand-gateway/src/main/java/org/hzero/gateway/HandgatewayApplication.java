package org.hzero.gateway;

import org.hzero.autoconfigure.gateway.EnableHZeroGateway;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableHZeroGateway
@EnableDiscoveryClient
//@MapperScan("org.hzero.gateway.helper.infra.mapper") //扫描范围，可以选择通配符写法
public class HandgatewayApplication {
    
        public static void main(String[] args) {
            try {
                new SpringApplicationBuilder(HandgatewayApplication.class)
                    .web(WebApplicationType.REACTIVE)
                    .run(args);
            } catch (Throwable e) {
                e.printStackTrace();
            }
        }

}