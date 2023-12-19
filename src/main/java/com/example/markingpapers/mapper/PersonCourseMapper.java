package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.PersonCourse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PersonCourseMapper {

  public List<PersonCourse> selectByPerson_id(@Param("id") String id);//把自己加入的筛选

  public List<PersonCourse> selectByPerson_idTea(@Param("id") String id);

  public List<PersonCourse> selectAll();

  public List<PersonCourse> selectAllByCourse_id(@Param("course_id") Integer course_id);

  public void insertAll(@Param("stuInfo") PersonCourse stuInfo);

  public PersonCourse selectAllByCourse_idAndPerson_id(@Param("person_id") String person_id ,@Param("course_id") Integer course_id);

  public List<PersonCourse> selectAllStuTeaByCourse_id(@Param("course_id")Integer course_id);

  public void deleteStu(@Param("stuInfo") PersonCourse stuInfo);

}
