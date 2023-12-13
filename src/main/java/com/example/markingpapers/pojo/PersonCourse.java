package com.example.markingpapers.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonCourse {

    String person_id;
    Integer course_id;
    String course_name;
    Integer status;
    String imageSrc;




}
