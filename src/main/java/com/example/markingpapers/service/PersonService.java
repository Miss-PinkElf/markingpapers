package com.example.markingpapers.service;

import com.example.markingpapers.pojo.Person;
import org.apache.ibatis.annotations.Param;

public interface PersonService {
    public Person selectByIdAndPwd(Person person);

    public Person selectById( String id);
    public void insertAll( Person personInfo);

    public void changeFaceImage(Person person);

    public void updateUserInfo( Person person);

    public void updateUserPwd(Person person);
}
