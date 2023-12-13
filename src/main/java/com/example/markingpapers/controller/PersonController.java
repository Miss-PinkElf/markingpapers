package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.PersonCourse;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.PersonCourseService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/Person")
public class PersonController {

    @Resource(name = "personCourseImpl")
    PersonCourseService personCourseService;
    @GetMapping("/courseList")
    public Result getCourseList(@RequestParam("PersonId") Integer PersonId)
    {
        List<PersonCourse> personCourseList=personCourseService.selectByPersonId(PersonId);
        return Result.success(personCourseList);
    }


}
