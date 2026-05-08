package com.student.demo2.config;



import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


/**
 * @Component ：把这个类交给Spring管理（固定写法）
 * 实现 MetaObjectHandler 接口：成为MyBatis-Plus的自动填充处理器
 */
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    //插入时自动填充
    // ===================== 1. 【新增数据】时触发 =====================
    /**
     * 重写接口的 insertFill 方法
     * 作用：执行 INSERT 语句（新增学生）的时候，自动填充字段
     */
    @Override
    public void insertFill(MetaObject metaObject){
        // 给实体类的 createTime 字段，填充【当前系统时间】
        this.strictInsertFill(
                metaObject,             //固定参数：MyBatis-Plus的工具对象
                "create_time",           //要填充的【实体类字段名】→ 对应你的 Student.createTime
                LocalDateTime::now,    //填充的值：获取当前最新时间（方法引用）
                LocalDateTime.class     // 实际填充的当前时间
        );
    }

    @Override
    public void updateFill(MetaObject metaObject){
        // 只给 updateTime 字段更新为【最新时间】
        // createTime 不修改，永远保留第一次创建的时间
        this.strictUpdateFill(
                metaObject,             //固定参数：MyBatis-Plus的工具对象
                "update_time",           //要填充的【实体类字段名】→ 对应你的 Student.updateTime
                LocalDateTime::now,    //填充的值：获取当前最新时间（方法引用）
                LocalDateTime.class    // 实际填充的当前时间
        );
    }
}
