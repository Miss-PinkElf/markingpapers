package com.example.markingpapers;

import com.example.markingpapers.mapper.PersonCourseMapper;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MarkingpapersApplicationTests {

    @Resource(name = "personCourseMapper")
    PersonCourseMapper personCourseMapper;
    @Test
    void contextLoads() {

        personCourseMapper.selectAll();

    }

}
