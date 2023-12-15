package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.Homework;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface HomeworkMapper {

    public void insertOne(@Param("homework") Homework homework);


    public List<Homework> queryAllByCourseId(@Param("courseId") Integer courseId);

    public Homework queryHomework(@Param("homework") Homework homework);

}
