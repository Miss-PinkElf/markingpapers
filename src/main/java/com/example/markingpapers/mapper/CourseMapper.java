package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.Course;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface CourseMapper {


    public Course selectByCourse_id(@Param("id") Integer id);

    public void insertAll(@Param("courseInfo") Course courseInfo);



}
