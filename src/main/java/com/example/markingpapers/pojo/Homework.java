package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Homework {
    Integer id;
    String teacher_id;
    Integer class_id;
    String class_name;
    String title;
    String content;
    LocalDateTime begin_time;
    LocalDateTime end_time;
    String  file;

    public Homework(String teacher_id, Integer class_id, String class_name, String title, String content, LocalDateTime begin_time, LocalDateTime end_time, String file) {
        this.teacher_id = teacher_id;
        this.class_id = class_id;
        this.class_name = class_name;
        this.title = title;
        this.content = content;
        this.begin_time = begin_time;
        this.end_time = end_time;
        this.file = file;
    }
}
