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
}
