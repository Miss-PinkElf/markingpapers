package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.Homework;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.HomeworkService;
import com.example.markingpapers.utils.LocalUpLoadUtils;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;
    @PostMapping("/addHomework")
    public Result addHomework(
            @RequestParam("title") String title,
            @RequestParam("teacher_id") String teacher_id,
            @RequestParam("class_id") Integer class_id,
            @RequestParam("class_name") String class_name,
            @RequestParam("content") String content,
            @RequestParam("begin_time") LocalDateTime beginTime,
            @RequestParam("end_time") LocalDateTime endTime,
            @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
        // 处理上传的数据
        // ...
       
        System.out.println("---file upload :--- ");
        String filePath=LocalUpLoadUtils.Upload(file);
        //Homework homework=new Homework(teacher_id,class_id,class_name,title,content,beginTime,endTime,filePath);
        //homeworkService.addOne(homework);
        return Result.success();
    }

}
