package com.example.markingpapers.exception;
import com.example.markingpapers.pojo.Result;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 处理JWT过期
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Result> handleExpiredJwtException(ExpiredJwtException ex) {
        log.info("--token过期");
        return new ResponseEntity<>(Result.error("JWT token expired"), HttpStatus.UNAUTHORIZED);
    }

    // 处理JWT解析错误
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<Result> handleJwtException(JwtException ex) {
        log.info("-处理JWT解析错误");
        return new ResponseEntity<>(Result.error("Invalid JWT token"), HttpStatus.BAD_REQUEST);
    }

    // 处理其他异常
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result> handleException(Exception ex) {
        ex.printStackTrace();
        log.info("--出错了--");
        return new ResponseEntity<>(Result.error("对不起，操作失败，请联系管理员"), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

