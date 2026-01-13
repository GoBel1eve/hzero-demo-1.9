package org.hzero.oauth;

import org.hzero.autoconfigure.oauth.EnableHZeroOauth;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
@EnableHZeroOauth
@EnableDiscoveryClient
@SpringBootApplication
@MapperScan({
        "org.hzero.**.mapper"
})
public class HandoauthApplication {
    
        public static void main(String[] args) {
            SpringApplication.run(HandoauthApplication.class, args);
        }

}