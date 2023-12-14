package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.PersonCourseMapper;
import com.example.markingpapers.service.PersonCourseService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonCourseImpl implements PersonCourseService {

    @Resource(name = "personCourseMapper")
    PersonCourseMapper personCourseMapper;
    @Override
    public List<com.example.markingpapers.pojo.PersonCourse> selectByPersonId(Integer id) {
        return personCourseMapper.selectByPerson_id(id);
    }
}
