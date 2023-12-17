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
    Integer homework_id;
    Integer course_id;
    String person_id;
    String person_name;
    String content;
    String notes;
    Double score;
    LocalDateTime create_time;

    public CourseHomeWork(Integer homework_id, Integer course_id, String person_id, String person_name, String content, Double score, LocalDateTime create_time) {
        this.homework_id = homework_id;
        this.course_id = course_id;
        this.person_id = person_id;
        this.person_name = person_name;
        this.content = content;
        this.score = score;
        this.create_time = create_time;
    }
}
