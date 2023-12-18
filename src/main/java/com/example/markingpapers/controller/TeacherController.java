package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.CourseHomeworkService;
import com.example.markingpapers.service.HomeworkService;
import com.example.markingpapers.service.PersonCourseService;
import com.example.markingpapers.utils.LocalUpLoadUtils;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/Teacher")
public class TeacherController {

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;

    @Resource(name = "personCourseServiceImpl")
    PersonCourseService personCourseService;

    @Resource(name = "courseHomeworkServiceImpl")
    CourseHomeworkService courseHomeworkService;
    @PostMapping("/addHomework")
    public Result addHomework(@RequestBody Homework homeworkInfo)
    {

        System.out.println(homeworkInfo);
        homeworkService.addOne(homeworkInfo);
        return Result.success();
    }

    @GetMapping ("/getHomeworkList")
    public Result getHomeworkList(@RequestParam Integer course_id,@RequestParam Integer homework_id)
    {
        System.out.println("course_id : "+course_id+ " home_id : "+homework_id);
        // 获取谁报了这门课  然后查 谁写了这门课的什么作业

        List<CourseHomeWork> courseHomeWorkList=new ArrayList<>();
        List<PersonCourse> personCourseList=personCourseService.selectAllByCourse_id(course_id);

        for(PersonCourse x:personCourseList)
        {
            CourseHomeWork courseHomeWork=courseHomeworkService.selectAllByCourse_idAndHomework_id(course_id,homework_id,x.getPerson_id());
            if(courseHomeWork==null)
                courseHomeWork=new CourseHomeWork(homework_id,course_id,x.getPerson_id(), x.getPerson_name(), null,null,null);
            else
            {
                courseHomeWork.setHomework_id(homework_id);

            }
            courseHomeWorkList.add(courseHomeWork);
        }

        return Result.success(courseHomeWorkList);
    }
    @PostMapping("/getHomeworkTeaContent")
    public Result getHomeworkTeaContent(@RequestBody Homework homeworkInfo)
    {
        Homework homework=homeworkService.queryHomework(homeworkInfo);
        return Result.success(homework);
    }

    @PostMapping("/getHomeworkStuContent")
    public Result getHomeworkStuContent(@RequestBody CourseHomeWork courseHomeWorkInfo)
    {
        CourseHomeWork courseHomeWork=courseHomeworkService.queryMySelfHomework(courseHomeWorkInfo);
        return  Result.success(courseHomeWork);
    }

    @PostMapping("/marking")
    public Result marking(@RequestBody CourseHomeWork scoreInfo)
    {
        System.out.println(scoreInfo);
        courseHomeworkService.updateOne(scoreInfo);
        return Result.success();
    }

}
