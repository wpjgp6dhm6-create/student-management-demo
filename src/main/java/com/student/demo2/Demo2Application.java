package com.student.demo2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.student.demo2.mapper")
public class Demo2Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo2Application.class, args);

        System.out.println("===========================================");
        System.out.println("学生管理系统启动成功！");
        System.out.println("访问地址: http://localhost:8080/page/students");
        System.out.println("接口列表: http://localhost:8080/student/list");
        System.out.println("文档地址: http://localhost:8080/doc.html");
        System.out.println("===========================================");
    }

}
