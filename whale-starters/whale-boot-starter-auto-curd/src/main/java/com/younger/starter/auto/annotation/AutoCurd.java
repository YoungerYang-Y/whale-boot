package com.younger.starter.auto.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @ClassName: AutoCurd
 * @Description: 自动生成增删改查注解，编译时注解
 * @Author: Yang
 * @Date: 2025/9/21 18:06
 * @Version: 1.0
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.SOURCE)
public @interface AutoCurd {
}
