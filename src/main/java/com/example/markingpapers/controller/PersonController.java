package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.CourseHomeworkService;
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

    @Resource(name = "personCourseServiceImpl")
    PersonCourseService personCourseService;

    @Resource(name = "personServiceImpl")
    PersonService personService;

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;

    @Resource(name = "courseHomeworkServiceImpl")
    CourseHomeworkService courseHomeworkService;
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

    @PostMapping("/queryMySelfHomework")
    public Result queryMySelfHomework(@RequestBody CourseHomeWork queryHomework)
    {
        CourseHomeWork courseHomeWork=courseHomeworkService.queryMySelfHomework(queryHomework);
        if(courseHomeWork==null)
            courseHomeWork=new CourseHomeWork();
        return  Result.success(courseHomeWork);
    }

    @PostMapping("/changeHomework")
    public Result changeHomework(@RequestBody CourseHomeWork homeWork)
    {

        CourseHomeWork courseHomeWork=courseHomeworkService.queryMySelfHomework(homeWork);

        if(courseHomeWork!=null)
            courseHomeworkService.updateOne(homeWork);
        else
            courseHomeworkService.insertOne(homeWork);

        return Result.success();
    }

    @PostMapping("/queryHomeworkContent")
    public Result queryHomeworkContent(@RequestBody Homework homeworkInfo)
    {
        System.out.println("-------\n"+homeworkInfo);
        Homework homework=homeworkService.queryHomework(homeworkInfo);
        return  Result.success(homework);
    }







}
