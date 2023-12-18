package com.example.markingpapers.service;

import com.example.markingpapers.pojo.Course;
import com.example.markingpapers.pojo.Result;
import org.springframework.web.bind.annotation.RequestParam;

public interface CourseService {

    public Course queryCourse(Integer course_id);

    public void createCourse(Course course);

}
