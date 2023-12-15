package com.example.markingpapers.service.impl;


import com.example.markingpapers.mapper.CourseHomeworkMapper;
import com.example.markingpapers.pojo.CourseHomeWork;
import com.example.markingpapers.service.CourseHomeworkService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class CourseHomeworkServiceImpl implements CourseHomeworkService {


    @Resource(name = "courseHomeworkMapper")
    CourseHomeworkMapper courseHomeworkMapper;
    @Override
    public CourseHomeWork queryMySelfHomework(CourseHomeWork courseHomeWork) {
            return courseHomeworkMapper.selectMyself(courseHomeWork);
    }

    @Override
    public void insertOne(CourseHomeWork courseHomeWork) {
        courseHomeworkMapper.insertAll(courseHomeWork);
    }

    @Override
    public void updateOne(CourseHomeWork courseHomeWork) {
        courseHomeworkMapper.update(courseHomeWork);
    }
}
