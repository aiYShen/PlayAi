package com.aiyun.playai.annotation;

import jakarta.validation.Constraint;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.messaging.handler.annotation.Payload;

/** AtLeastOnePresent interface. */
@Documented
@Constraint(validatedBy = AtLeastOnePresentValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface AtLeastOnePresent {

  String message() default "查询条件不能全部为空，请至少填写一个有效属性";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};

  /**
   * 忽略不计入“有效条件”的字段名（如 pageNum, pageSize）
   */
  String[] ignoreFields() default {};
}