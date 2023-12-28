package com.example.markingpapers.service;

import com.example.markingpapers.pojo.TaskSignIn;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TaskSignInService {


    void insertTaskSignIn( TaskSignIn taskSignIn);

    List<TaskSignIn> selectTaskSignInByCourse_id( Integer course_id);

}
