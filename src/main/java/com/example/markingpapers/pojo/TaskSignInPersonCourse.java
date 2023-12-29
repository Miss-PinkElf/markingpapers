package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
//哪个人在哪一个课程上签了哪一次到
public class TaskSignInPersonCourse {
    String person_id;
    String person_name;
    Integer course_id;
    Integer taskSign_id;
    Integer status;
    LocalDateTime create_time;
}
