package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
//签到任务封装
public class TaskSignIn {
    Integer id;
    String title;
    Integer course_id;
    LocalDateTime begin_time;
    LocalDateTime end_time;
    String code;
    Integer status;
}
