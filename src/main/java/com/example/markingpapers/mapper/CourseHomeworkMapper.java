package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.CourseHomeWork;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseHomeworkMapper {

    public CourseHomeWork selectMyself(@Param("mySelf") CourseHomeWork mySelf);

    public void insertAll(@Param("homework") CourseHomeWork homeWork);

    public void update(@Param("homework") CourseHomeWork homeWork);
}
