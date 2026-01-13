package org.hzero.iam;

import org.hzero.autoconfigure.iam.saas.EnableHZeroIamSaas;
import org.mybatis.spring.annotation.MapperScan;
import org.mybatis.spring.annotation.MapperScans;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;

@EnableHZeroIamSaas
@EnableDiscoveryClient
@SpringBootApplication
@MapperScan({
        "org.hzero.**.mapper"
//        "org.hzero.iam.**.mapper",
//        "org.hskp.domain.mapper",
//        "io.choerodon.mybatis.common"
})
public class HandiamsaasApplication {
    
        public static void main(String[] args) {
            SpringApplication.run(HandiamsaasApplication.class, args);
        }

}