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
    int status;

    public Person(String id, String password) {
        this.id = id;
        this.password = password;
    }

}
