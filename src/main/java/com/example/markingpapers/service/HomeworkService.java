package com.example.markingpapers.service;

import com.example.markingpapers.pojo.Homework;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HomeworkService {
    public void addOne(Homework homework);

    public List<Homework> queryAllByCourseId(Integer course_id);

    public Homework queryHomework(Homework homework);
}
