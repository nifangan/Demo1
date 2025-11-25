package cn.kgc.boot.vue;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("cn.kgc.boot.vue.mapper")   // 持久层代码的扫描
public class SpringbootVueBackApplication {

    // java程序入口
    public static void main(String[] args) {
        SpringApplication.run(SpringbootVueBackApplication.class, args);
    }

}