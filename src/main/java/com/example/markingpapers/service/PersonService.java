package com.example.markingpapers.service;

import com.example.markingpapers.pojo.Person;

public interface PersonService {
    public Person selectByIdAndPwd(Person person);
}
