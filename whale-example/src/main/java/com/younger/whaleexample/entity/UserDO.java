package com.younger.whaleexample.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.younger.starter.auto.annotation.AutoCurd;
import lombok.Data;

/**
 * @ClassName: DemoDO
 * @Description: 实体类
 * @Author: Yang
 * @Date: 2025/9/21 19:46
 * @Version: 1.0
 */
@Data
@AutoCurd
@TableName("user")
public class UserDO {
    @TableId(value = "id", type = IdType.AUTO)
    private String id;
    @TableField(value = "name")
    private String name;
    @TableField(value = "age")
    private String age;
    @TableField(value = "sex")
    private String sex;
}
