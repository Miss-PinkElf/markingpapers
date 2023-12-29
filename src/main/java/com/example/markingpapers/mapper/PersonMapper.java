package com.example.markingpapers.mapper;

import com.example.markingpapers.pojo.Person;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface PersonMapper {

    public Person Login(@Param("person") Person person);

    public Person selectById(@Param("id") String id);

    public void insertAll(@Param("personInfo") Person personInfo);

    public  void  changeFaceImage(@Param("person") Person person);

    public void updateUserInfo(@Param("person") Person person);

    public void updateUserPwd(@Param("person") Person person);
}
