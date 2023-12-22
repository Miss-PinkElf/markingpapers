package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Person {

    String id;
    String password;
    String token;
    String realName;
    String school;
    String college;
    String real_class;
    String slogan;
    String name;
    String email;
    String imgSrc;
    Integer status;

    public Person(String id, String realName, String school) {
        this.id = id;
        this.realName = realName;
        this.school = school;
    }
}
