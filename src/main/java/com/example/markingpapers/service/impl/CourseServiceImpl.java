package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.CourseMapper;
import com.example.markingpapers.pojo.Course;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.CourseService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

@Service
public class CourseServiceImpl implements CourseService {

    @Resource(name = "courseMapper")
    CourseMapper courseMapper;
    @Override
    public Course queryCourse(Integer course_id) {
        return courseMapper.selectByCourse_id(course_id);
    }

    @Override
    public void createCourse(Course course) {
        courseMapper.insertAll(course);
    }
}
