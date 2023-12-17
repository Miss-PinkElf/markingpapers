package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@NoArgsConstructor
@AllArgsConstructor
//用来 封装 当老师改作业的时候 知道谁 写了什么作业 作业内容是
public class PersonHomework {


    String person_id;
    Integer course_id;
    Integer homework_id;
    String realName;
    Double score;
    LocalDateTime create_time;
    Integer status;

}
