package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.TaskSignInPersonCourseMapper;
import com.example.markingpapers.pojo.TaskSignInPersonCourse;
import com.example.markingpapers.service.TaskSignInPersonCourseService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskSignInPersonCourseServiceImpl implements TaskSignInPersonCourseService {
    @Resource(name = "taskSignInPersonCourseMapper")
    TaskSignInPersonCourseMapper taskSignInPersonCourseMapper;
    @Override
    public void doSignInStu(TaskSignInPersonCourse info) {

        taskSignInPersonCourseMapper.insertOne(info);

    }

    @Override
    public TaskSignInPersonCourse selectByIds(String person_id, Integer course_id, Integer taskSign_id) {
        return taskSignInPersonCourseMapper.selectByIds(person_id,course_id,taskSign_id);
    }

    @Override
    public List<TaskSignInPersonCourse> selectHasDoSignInStu(Integer course_id, Integer taskSign_id) {
        return  taskSignInPersonCourseMapper.selectHasDoSignInStu(course_id,taskSign_id);
    }
}
