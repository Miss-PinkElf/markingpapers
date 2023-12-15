package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.HomeworkMapper;
import com.example.markingpapers.pojo.Homework;
import com.example.markingpapers.service.HomeworkService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class HomeworkImpl implements HomeworkService {
    @Resource(name = "homeworkMapper")
    HomeworkMapper homeworkMapper;

    @Override
    public void addOne(Homework homework) {
        homeworkMapper.insertOne(homework);
    }

    @Override
    public List<Homework> queryAllByCourseId(Integer course_id) {

        return homeworkMapper.queryAllByCourseId(course_id);

    }

    @Override
    public Homework queryHomework(Homework homework) {
        return homeworkMapper.queryHomework(homework);
    }


}
