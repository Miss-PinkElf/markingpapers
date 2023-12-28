package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.TaskSignInMapper;
import com.example.markingpapers.pojo.TaskSignIn;
import com.example.markingpapers.service.TaskSignInService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskSignInServiceImpl implements TaskSignInService {
    @Resource(name = "taskSignInMapper")
    TaskSignInMapper taskSignInMapper;
    @Override
    public void insertTaskSignIn(TaskSignIn taskSignIn) {
            taskSignInMapper.insertTaskSignIn(taskSignIn);
    }

    @Override
    public List<TaskSignIn> selectTaskSignInByCourse_id(Integer course_id) {
        return taskSignInMapper.selectTaskSignInByCourse_id(course_id);
    }
}
