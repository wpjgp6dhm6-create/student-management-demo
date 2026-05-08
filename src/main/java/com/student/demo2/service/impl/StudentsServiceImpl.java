package com.student.demo2.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.student.demo2.entity.Student;
import com.student.demo2.service.StudentService;
import com.student.demo2.mapper.StudentMapper;
import org.springframework.stereotype.Service;

/**
 * @Service
 * 将当前类交给Spring容器管理，代表业务逻辑层
 */
@Service
public class StudentsServiceImpl extends ServiceImpl<StudentMapper, Student>
    implements StudentService {
    // 简单单表CRUD，无需自己写业务代码，MP全部封装好
}




