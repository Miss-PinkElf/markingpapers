package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.TaskSignInPersonCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TaskSignInPersonCourseMapper {

    public void insertOne(@Param("info")TaskSignInPersonCourse info);

    public TaskSignInPersonCourse selectByIds(@Param("person_id") String person_id,@Param("course_id") Integer course_id,@Param("taskSign_id") Integer taskSign_id);

    public List<TaskSignInPersonCourse> selectHasDoSignInStu(@Param("course_id") Integer course_id,@Param("taskSign_id") Integer taskSign_id);
}
