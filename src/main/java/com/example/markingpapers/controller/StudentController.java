package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.HomeworkService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stu")
public class StudentController {


    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;
    @GetMapping("queryAll")
    public Result queryAll()
    {
        return Result.success(homeworkService.queryAll());
    }

}
