package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.*;
import com.example.markingpapers.service.impl.TaskSignInPersonCourseServiceImpl;
import com.example.markingpapers.utils.JwtUtils;
import com.example.markingpapers.utils.MailUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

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

    @Resource(name = "taskSignInPersonCourseServiceImpl")
    TaskSignInPersonCourseServiceImpl taskSignInPersonCourseService;
    @GetMapping("/courseListJoined")
    public Result getCourseList(@RequestParam(required = false) String id)
    {
        System.out.println("id : "+id);
        List<PersonCourse> personCourseList=personCourseService.selectByPersonId(id);
        return Result.success(personCourseList);
    }

    @GetMapping("/courseListTaught")
    public Result courseListTaught(@RequestParam(required = false)String id)
    {
        System.out.println("id : "+id);
        List<PersonCourse> personCourseList=personCourseService.selectByPerson_idTea(id);
        return Result.success(personCourseList);
    }

    @PostMapping("/Login")
    public Result Login(@RequestBody Person person)
    {
        Person person1= personService.selectByIdAndPwd(person);
        if(person1!=null)
        {
            Map<String,Object> map=new HashMap<>();

            String id=person1.getId();
            map.put("person_id",id);
            String token= JwtUtils.generateJwt(map);
            person1.setToken(token);
            return Result.success(person1);
        }
        else
            return Result.error("用户名或密码错误");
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

    @PostMapping("/createCourse")
    public Result createCourse(@RequestBody Course courseInfo)
    {
        courseService.createCourse(courseInfo);
        System.out.println(courseInfo);

        PersonCourse personCourse=new PersonCourse(courseInfo.getId(),courseInfo.getPerson_id(),courseInfo.getPerson_name(),courseInfo.getCourse_name(),1);

        personCourseService.joinCourse(personCourse);
        return Result.success();
    }


    @GetMapping("/getCourseName")
    public Result getCourseName(@RequestParam Integer course_id)
    {
        String course_name=courseService.queryCourse(course_id).getCourse_name();
        return Result.success(course_name);
    }

    @GetMapping("/queryPerson")
    public Result queryPerson(@RequestParam String id)
    {
        Person person=personService.selectById(id);
        if(person==null)
            return Result.success();
        else
            return Result.error("用户名重复");
    }

    @PostMapping("/sign")
    public Result signPerson(@RequestBody Person personInfo)
    {
        
        System.out.println(personInfo);
        personService.insertAll(personInfo);
        return Result.success();
    }

    @GetMapping("/sendEmailCode")
    public Result sendEmailCode(@RequestParam(name = "email") String email)
    {
        Random random = new Random();
        int code= 1000 + random.nextInt(9000);
        MailUtils.sendMail(email,Integer.toString(code),"验证码");
        return Result.success(code);
    }

    @PostMapping("/changeFaceImage")
    public Result changeFaceImage(@RequestBody Person person)
    {
        log.info("changeFaceImage person{}",person);
        personService.changeFaceImage(person);
        return Result.success();
    }

    @PostMapping("/doSignInStu")
    public Result doSignInStu (@RequestBody TaskSignInPersonCourse info)
    {
        System.out.println(info);
        taskSignInPersonCourseService.doSignInStu(info);
        return  Result.success();
    }

    @PostMapping("/isDoSignInStu")
    public Result isDoSignInStu (@RequestBody TaskSignInPersonCourse info)
    {//是否签到了
        System.out.println(info);
        if(taskSignInPersonCourseService.selectByIds(info.getPerson_id(),info.getCourse_id(),info.getTaskSign_id())==null)
            return Result.error("未签到");
        return  Result.success();
    }
    @PostMapping("/updateUserInfo")
    public  Result updateUserInfo(@RequestBody Person info)
    {
        personService.updateUserInfo(info);
        return Result.success();
    }

    @PostMapping("/updateUserPwd")
    public  Result updateUserPwd(@RequestBody Person inputInfo)
    {
        System.out.println(inputInfo);
        personService.updateUserPwd(inputInfo);
        return Result.success();
    }











}
