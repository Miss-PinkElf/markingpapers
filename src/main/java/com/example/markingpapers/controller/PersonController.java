package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.Homework;
import com.example.markingpapers.pojo.Person;
import com.example.markingpapers.pojo.PersonCourse;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.service.HomeworkService;
import com.example.markingpapers.service.PersonCourseService;
import com.example.markingpapers.service.PersonService;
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

    @Resource(name = "personServiceImpl")
    PersonService personService;

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;
    @GetMapping("/courseList")
    public Result getCourseList(@RequestParam("id") Integer id)
    {
        System.out.println("id : "+id);
        List<PersonCourse> personCourseList=personCourseService.selectByPersonId(id);
        return Result.success(personCourseList);
    }

    @PostMapping("/Login")
    public Result Login(@RequestBody Person person)
    {
        Person person1= personService.selectByIdAndPwd(person);
        return Result.success(person1);
    }

    @GetMapping("/homeworkList")
    public Result getHomeworkList(@RequestParam("course_id") Integer course_id)
    {
        List<Homework> homeworkList=homeworkService.queryAllByCourseId(course_id);
        return Result.success(homeworkList);
    }







}
