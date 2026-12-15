package com.aiyun.playai.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/** AtLeastOnePresentValidator class. */
public class AtLeastOnePresentValidator implements ConstraintValidator<AtLeastOnePresent, Object> {

  private Set<String> ignored;

  @Override
  public void initialize(AtLeastOnePresent annotation) {
    this.ignored = new HashSet<>(Arrays.asList(annotation.ignoreFields()));
  }

  @Override
  public boolean isValid(Object value, ConstraintValidatorContext context) {
    if (value == null) {
      return false;
    }

    Class<?> clazz = value.getClass();
    while (clazz != null && clazz != Object.class) {
      for (Field field : clazz.getDeclaredFields()) {
        if (Modifier.isStatic(field.getModifiers()) || ignored.contains(field.getName())) {
          continue;
        }
        field.setAccessible(true);
        try {
          Object fieldVal = field.get(value);
          if (isMeaningful(fieldVal)) {
            return true;
          }
        } catch (IllegalAccessException e) {
          // 忽略无法访问的字段，继续检查其他字段
        }
      }
      clazz = clazz.getSuperclass();
    }
    return false;
  }

  private boolean isMeaningful(Object val) {
    if (val == null) {
      return false;
    }
    if (val instanceof CharSequence) {
      // 过滤 "" 和纯空白字符 "   "
      return val.toString().trim().length() > 0;
    }
    if (val instanceof Collection<?>) {
      return !((Collection<?>) val).isEmpty();
    }
    if (val instanceof Map<?, ?>) {
      return !((Map<?, ?>) val).isEmpty();
    }
    if (val.getClass().isArray()) {
      return java.lang.reflect.Array.getLength(val) > 0;
    }
    // 数字、布尔、日期/时间对象等非 null 即视为有值
    return true;
  }
}