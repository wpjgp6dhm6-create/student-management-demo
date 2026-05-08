package com.student.demo2.entity;

import com.baomidou.mybatisplus.annotation.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

/**
 *
 * @TableName 绑定数据库中的student表
 */
@TableName(value ="student")
/**
 * lombok注解
 */
@Data
public class Student {
    /**
     * @TableId注解:指定主键生成策略
     * type = IdType.AUTO:指定主键生成策略为自增
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    //姓名：不能为空，提示信息
    @NotBlank(message = "姓名不能为空")
    private String name;

    //年龄:必须为正数，不能为null
    @NotNull(message = "年龄不能为空")
    @Positive(message = "年龄必须为正数")
    private Integer age;

    //性别:不能为空
    @NotBlank(message = "性别不能为空")
    private String gender;

    //逻辑删除字段(软删除):企业不是真的删数据，删除了显示1，未删除显示0
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间：插入数据时自动填充
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间：更新数据时自动填充
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}