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
}
