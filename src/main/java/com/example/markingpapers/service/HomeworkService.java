package com.example.markingpapers.service;

import com.example.markingpapers.pojo.Homework;

import java.util.List;

public interface HomeworkService {
    public void addOne(Homework homework);

    public List<Homework> queryAllByCourseId(Integer course_id);
}
