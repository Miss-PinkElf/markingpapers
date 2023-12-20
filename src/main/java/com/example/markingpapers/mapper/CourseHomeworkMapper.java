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

    public CourseHomeWork selectAllByCourse_idAndHomework_id(@Param("course_id") Integer course_id ,@Param("homework_id") Integer homework_id,@Param("person_id") String person_id);

    //public Integer countNoSubmit(@Param("course_id") Integer course_id ,@Param("homework_id") Integer homework_id);
}
