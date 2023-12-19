package com.example.markingpapers.service;

import com.example.markingpapers.pojo.PersonCourse;
import com.example.markingpapers.pojo.Result;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface PersonCourseService {

    public List<PersonCourse> selectByPersonId(String id);

    public List<PersonCourse> selectAllByCourse_id(Integer course_id);
    public void joinCourse(PersonCourse stuInfo);

    public PersonCourse isJoin(String person_id,Integer course_id);

    public List<PersonCourse> selectByPerson_idTea(String id);

    public List<PersonCourse> selectAllStuTeaByCourse_id(Integer course_id);

    public void deleteStu(@Param("stuInfo") PersonCourse stuInfo);
}
