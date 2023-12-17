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
    Integer class_id;
    String title;
    String content;
    LocalDateTime begin_time;
    LocalDateTime end_time;
    Integer status;

    public Homework(Integer id, String title, LocalDateTime begin_time, LocalDateTime end_time) {
        this.id = id;
        this.title = title;
        this.begin_time = begin_time;
        this.end_time = end_time;
    }

    public Homework(Integer class_id, String title, String content, LocalDateTime begin_time, LocalDateTime end_time, Integer status) {
        this.class_id = class_id;
        this.title = title;
        this.content = content;
        this.begin_time = begin_time;
        this.end_time = end_time;
        this.status = status;
    }
}
