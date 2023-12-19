package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.PersonCourseMapper;
import com.example.markingpapers.pojo.PersonCourse;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.PersonCourseService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
@Component
@Service
public class PersonCourseServiceImpl implements PersonCourseService {

    @Resource(name = "personCourseMapper")
    PersonCourseMapper personCourseMapper;
    @Override
    public List<com.example.markingpapers.pojo.PersonCourse> selectByPersonId(String id) {
        return personCourseMapper.selectByPerson_id(id);//把自己加入的课程筛选
    }

    @Override
    public List<PersonCourse> selectAllByCourse_id(Integer course_id) {
        return personCourseMapper.selectAllByCourse_id(course_id);
    }

    @Override
    public void joinCourse(PersonCourse stuInfo) {
        personCourseMapper.insertAll(stuInfo);
    }

    @Override
    public PersonCourse isJoin(String person_id, Integer course_id) {
        return personCourseMapper.selectAllByCourse_idAndPerson_id(person_id,course_id);
    }

    @Override
    public List<PersonCourse> selectByPerson_idTea(String id) {
        return personCourseMapper.selectByPerson_idTea(id);
    }

    @Override
    public List<PersonCourse> selectAllStuTeaByCourse_id(Integer course_id) {
        return personCourseMapper.selectAllStuTeaByCourse_id(course_id);
    }

    @Override
    public void deleteStu(PersonCourse stuInfo) {
        personCourseMapper.deleteStu(stuInfo);
    }
}
