package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonCourse {
    Integer course_id;
    String person_id;
    String person_name;
    String course_name;
    Integer status;
    String imageSrc;

    public PersonCourse(Integer course_id, String person_id, String person_name, String course_name, Integer status) {
        this.course_id = course_id;
        this.person_id = person_id;
        this.person_name = person_name;
        this.course_name = course_name;
        this.status = status;
    }
}
