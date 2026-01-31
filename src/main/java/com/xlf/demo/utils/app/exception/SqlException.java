package com.xlf.demo.utils.app.exception;

import com.xlf.utility.mvc.exception.extend.PostgreSqlExceptionHandler;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局SQL异常处理类，用于拦截并处理系统中的SQL相关异常。
 * <p>
 * 该类继承自 {@code MysqlExceptionHandler}，专门处理与数据库操作相关的
 * 异常情况，并提供统一的异常响应。其设计目的是将数据库异常对外屏蔽，
 * 提供更友好的错误提示，防止内部数据库信息泄露。
 * <p>
 * 通过使用 {@code @RestControllerAdvice} 和 {@code @Order} 注解，
 * 该类会以高优先级应用于全局控制器范围内的异常处理，确保捕获数据库相关的
 * {@code RuntimeException} 并返回标准化的错误响应。
 * <p>
 * NOTICE: 开发人员应仔细自定义异常处理逻辑以避免对性能造成过多影响，
 * 且异常信息应记录日志以便于后期排查问题。
 *
 * @author xiao_lfeng
 * @version 2.0.1
 * @since 2.0.1
 */
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class SqlException extends PostgreSqlExceptionHandler {
}
