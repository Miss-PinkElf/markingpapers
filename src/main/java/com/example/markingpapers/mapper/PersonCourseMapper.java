package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.PersonCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PersonCourseMapper {

  public List<PersonCourse> selectByPerson_id(@Param("id") Integer id);

  public List<PersonCourse> selectAll();
}
