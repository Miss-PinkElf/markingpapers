package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.*;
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

    @Resource(name = "courseServiceImpl")
    CourseService courseService;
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
    @GetMapping("/queryCourse")
    public Result queryCourse(@RequestParam Integer course_id)
    {
        Course course=courseService.queryCourse(course_id);
        if(course==null)
            return Result.error("未找到");
        else
            return Result.success(course);
    }

    @PostMapping("/joinCourse")
    public Result joinCourse(@RequestBody PersonCourse stuInfo)
    {
        personCourseService.joinCourse(stuInfo);
        return Result.success();
    }

    @GetMapping("/isJoin")
    public Result isJoin(@RequestParam String person_id,@RequestParam Integer course_id)
    {
        PersonCourse personCourse=personCourseService.isJoin(person_id,course_id);
        if(personCourse==null)
            return Result.success();
        else
            return Result.error("已经加入");
    }







}
