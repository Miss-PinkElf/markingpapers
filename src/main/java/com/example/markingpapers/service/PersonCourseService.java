package com.example.markingpapers.service;

import com.example.markingpapers.pojo.PersonCourse;

import java.util.List;

public interface PersonCourseService {

    public List<PersonCourse> selectByPersonId(Integer id);
}
