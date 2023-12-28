package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.TaskSignIn;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface TaskSignInMapper {

    List<TaskSignIn> selectExpiredTaskSign();

    void updateTaskStatus(@Param("id") Integer id, @Param("status") Integer status);

    void insertTaskSignIn(@Param("taskSignIn") TaskSignIn taskSignIn);

    List<TaskSignIn> selectTaskSignInByCourse_id(@Param("course_id") Integer course_id);
}

