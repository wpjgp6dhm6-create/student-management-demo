package com.student.demo2.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.student.demo2.common.BusinessException;
import com.student.demo2.common.Result;
import com.student.demo2.common.ResultCode;
import com.student.demo2.entity.Student;
import com.student.demo2.service.StudentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.apache.bcel.classfile.Code;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @RestController
 * 专门用于前后端分离
 * 等同于 @Controller + @ResponseBody
 * 所有方法返回值自动转为JSON给到前端Vue
 */
@RestController
/**
 * @RequestMapping("/student")
 * 统一接口访问前缀
 * 所有接口地址都以 /student 开头
 */
@RequestMapping("/student")
// @Slf4j 日志记录：换掉sout，更简洁
@Slf4j
public class StudentController {

    /**
     * @Autowired
     * 自动依赖注入
     * 自动把Service对象注入进来，调用业务方法
     */
    @Autowired
    private StudentService studentService;

    //1.查询所有学生信息
    @GetMapping("/list")
    public Result<List<Student>> findAll(){
        // 流程：Controller → Service → Mapper → 数据库
        return Result.success(studentService.list());
    }

    //2.根据id查询单个学生信息
    @GetMapping("/id")
    public Result<Student> findById(Integer id){
//  原：      return studentService.getById(id);
        return Result.success(studentService.getById(id));
    }

    // 3. 新增学生 —— 增
    @PostMapping("/add")
    // @RequestBody:接收前端vue传来的json对象
    //boolean:true或者false,表示是否操作成功
    // @Valid:用于校验参数
    public Result<Boolean> addStudent(@Valid @RequestBody(required = false) Student student){
        //save方法：新增或修改，如果id为空则新增，如果id不为空则修改
//        return studentService.save(student);
        return Result.success(studentService.save(student));
    }

    //4.修改学生信息
    @PostMapping("/update")
    public Result<Boolean> updateStudent(@Valid @RequestBody Student student){
        //先查询学生是否存在
        Student exitStudent = studentService.getById(student.getId());
        if(exitStudent==null){
            //抛出自定义异常，全局处理器自动返回Result
            throw new BusinessException(ResultCode.STUDENT_NOT_FOUND);
        }
        //再判断是否逻辑删除
        if(exitStudent.getIsDeleted() == 1){
            throw new BusinessException((ResultCode.STUDENT_DELETED));
        }
        //修改
        boolean update = studentService.updateById(student);
        if(update){
            log.info("修改学生成功，ID：{}",student.getId());
        }
        return Result.success(update);
    }

    //5.删除学生信息
    @DeleteMapping("/delete/{id}")
    //@PathVariable 是 Spring MVC 中的一个注解，用于从 URL 路径中获取参数。
    public Result<Boolean> deleteStudent(@PathVariable Integer id){

//        return studentService.removeById(id);
        return Result.success(studentService.removeById(id));
    }

    //6.分页查询
    @GetMapping("/page")
    public Result<com.baomidou.mybatisplus.core.metadata.IPage<Student>> findPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "5") Integer pageSize)
    {
        //创建分页对象：pageNum（当前页）,pageSize(每页条数)
        Page<Student> page = new Page<>(pageNum, pageSize);
        //调用MP方法，自动分页查询
//        return studentService.page(page);
        return Result.success(studentService.page(page));
    }

    //7.多条件查询
    @GetMapping("/search")
    public Result<List<Student>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Integer maxAge,
            @RequestParam(required = false) Integer minAge) {

        //mybatis-plus专门用来拼接sql查询条件的工具
        LambdaQueryWrapper<Student>wrapper = new LambdaQueryWrapper<>();

        //like：模糊查询（比如查名字姓张的同学）
        wrapper.like(name != null, Student::getName, name);
        //eq：等于查询（比如查性别为男的同学）
        wrapper.eq(gender !=null,Student::getGender,gender);
        //ge:大于等于查询（比如查年龄大于等于18的同学）
        wrapper.ge(maxAge != null, Student::getAge, maxAge);
        //le:小于等于查询（比如查年龄小于等于25的同学）
        wrapper.le(minAge != null, Student::getAge, minAge);
//        return studentService.list(wrapper);
        return Result.success(studentService.list(wrapper));
    }



}
