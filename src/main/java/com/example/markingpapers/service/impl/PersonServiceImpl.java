package com.example.markingpapers.service.impl;

import com.example.markingpapers.mapper.PersonMapper;
import com.example.markingpapers.pojo.Person;
import com.example.markingpapers.service.PersonService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class PersonServiceImpl implements PersonService {


    @Resource(name = "personMapper")
    PersonMapper personMapper;
    @Override
    public Person selectByIdAndPwd(Person person) {
        return personMapper.Login(person);
    }

    @Override
    public Person selectById(String id) {
        return personMapper.selectById(id);
    }

    @Override
    public void insertAll(Person personInfo) {
     personMapper.insertAll(personInfo);
    }

    @Override
    public void changeFaceImage(Person person) {
        personMapper.changeFaceImage(person);
    }

    @Override
    public void updateUserInfo(Person person) {
        personMapper.updateUserInfo(person);
    }

    @Override
    public void updateUserPwd(Person person) {
        personMapper.updateUserPwd(person);
    }


}
