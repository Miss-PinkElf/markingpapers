package com.example.markingpapers.service;

import com.example.markingpapers.pojo.TaskSignInPersonCourse;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TaskSignInPersonCourseService {

    public void doSignInStu(TaskSignInPersonCourse info);

    public TaskSignInPersonCourse selectByIds( String person_id,  Integer course_id,  Integer taskSign_id);

    public List<TaskSignInPersonCourse> selectHasDoSignInStu( Integer course_id,  Integer taskSign_id);
}
