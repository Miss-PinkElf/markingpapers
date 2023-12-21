package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.CourseHomeworkService;
import com.example.markingpapers.service.HomeworkService;
import com.example.markingpapers.service.PersonCourseService;
import com.example.markingpapers.service.PersonService;
import com.example.markingpapers.utils.LocalUpLoadUtils;
import com.example.markingpapers.utils.ReadExcelUtils;
import jakarta.annotation.Resource;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.DataSource;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/Teacher")
public class TeacherController {

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;

    @Resource(name = "personCourseServiceImpl")
    PersonCourseService personCourseService;

    @Resource(name = "courseHomeworkServiceImpl")
    CourseHomeworkService courseHomeworkService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private DataSource dataSource;

    @Resource(name = "personServiceImpl")
    PersonService personService;

    private final EntityManager entityManager;

    // 构造函数，注入 EntityManager
    public TeacherController(EntityManager entityManager) {
        this.entityManager = entityManager;
    }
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
    @PostMapping("/ImportStu")
    public Result ImportStu(@RequestBody Result stuInfo) throws FileNotFoundException {
        //code 为course_id data 为文件地址  msg 为课程名
        System.out.println("--ImportStu--\n"+stuInfo);

        String url = (String) stuInfo.getData();
        // Split the URL by "/"
        String[] parts = url.split("/");
        // The file name is the last part of the URL
        String fileName = parts[parts.length - 1];
        System.out.println("File name: " + fileName);
        String filePath="D:\\BaiduNetdiskDownload\\image\\"+fileName;
        Integer course_id=stuInfo.getCode();
        String course_name=stuInfo.getMsg();
        ReadExcelUtils.importStuFormExcel(course_id,filePath,course_name);
        return Result.success();
    }

    @GetMapping("/getStuList")
    public Result getStuList(@RequestParam Integer course_id)
    {
        List<Person> personList=new ArrayList<>();
       List<PersonCourse> personCourseList=personCourseService.selectAllStuTeaByCourse_id(course_id);
       for(PersonCourse x:personCourseList)
       {
            Person person=personService.selectById(x.getPerson_id());
            if(person==null)
                person=new Person(x.getPerson_id(),x.getPerson_name(),"未注册请提醒注册");
            if(x.getStatus()==1)
                person.setStatus(1);

            personList.add(person);
       }
       return Result.success(personList);
    }

    @PostMapping("/deleteStu")
    public Result deleteStu(@RequestBody PersonCourse stuInfo)
    {
        System.out.println(stuInfo);
        personCourseService.deleteStu(stuInfo);
        return Result.success();
    }

    @PostMapping("/deleteStuList")
    public Result deleteStuList(@RequestBody List<PersonCourse> stuInfoList)
    {
        System.out.println(stuInfoList);
        for(PersonCourse x:stuInfoList)
        {
            personCourseService.deleteStu(x);
        }
        return Result.success();
    }
    @GetMapping("/countNotSubmit")
    public Result countNotSubmit(@RequestParam Integer course_id ,Integer homework_id)
    {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("CountNotSubmittedStudents");
        query.registerStoredProcedureParameter("course_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("homework_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("not_submitted_count", Integer.class, ParameterMode.OUT);

        query.setParameter("course_id", course_id);
        query.setParameter("homework_id", homework_id);

        query.execute();

        Integer notSubmittedCount = (Integer) query.getOutputParameterValue("not_submitted_count");

        // 创建并返回 Result 对象
        return Result.success(notSubmittedCount);
    }



}
