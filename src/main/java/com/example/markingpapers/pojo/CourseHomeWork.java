package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseHomeWork {

    Integer id;
    Integer course_id;
    Integer person_id;
    String content;
    Double score;
    LocalDateTime create_time;

}
