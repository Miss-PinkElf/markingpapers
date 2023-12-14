package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.Person;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PersonMapper {

    public Person Login(@Param("person") Person person);
}
