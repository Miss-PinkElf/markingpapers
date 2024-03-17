package com.example.markingpapers.exception;
import com.example.markingpapers.pojo.Result;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 处理JWT过期
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Result> handleExpiredJwtException(ExpiredJwtException ex) {
        log.info("--token过期");
        return new ResponseEntity<>(Result.error("token 过期 重新登录"), HttpStatus.UNAUTHORIZED);
    }

    // 处理JWT解析错误
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<Result> handleJwtException(JwtException ex) {
        log.info("-处理JWT解析错误");
        return new ResponseEntity<>(Result.error("token 解析失败 重新登录"), HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN) // 设置为 403 Forbidden 状态
    public ResponseEntity<Result> handleIllegalStateException(IllegalStateException e) {
        // 打印堆栈跟踪（可选）
        e.printStackTrace();

        // 记录日志（可选）
        log.info("权限异常：", e);

        // 返回带有自定义错误消息的 Result 对象
        return new ResponseEntity<>(Result.error("无权限访问"), HttpStatus.FORBIDDEN);
    }



}

