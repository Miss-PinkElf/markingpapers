package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.*;
import com.example.markingpapers.service.*;
import com.example.markingpapers.utils.LocalUpLoadUtils;
import com.example.markingpapers.utils.ReadExcelUtils;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.example.markingpapers.utils.JwtUtils.parseJWT;

abstract class baseController{

    @Resource(name = "personCourseServiceImpl")
    PersonCourseService personCourseService;
    protected HttpServletRequest request;
    @ModelAttribute
    public void setRequest(HttpServletRequest request){
        this.request=request;

    }
    protected void isValid(Integer course_id){
        String token=request.getHeader("token");
        Claims claims = parseJWT(token);
        String person_id= (String) claims.get("person_id");
        PersonCourse personCourse=personCourseService.isJoin(person_id,course_id);
        if(personCourse.getStatus()!=1)
            throw new IllegalStateException("用户无权限访问此课程");
    }
}
@RestController
@RequestMapping("/Teacher")
public class TeacherController extends baseController{

    @Resource(name = "homeworkImpl")
    HomeworkService homeworkService;

    @Resource(name = "personCourseServiceImpl")
    PersonCourseService personCourseService;

    @Resource(name = "courseHomeworkServiceImpl")
    CourseHomeworkService courseHomeworkService;


    @Resource(name = "personServiceImpl")
    PersonService personService;

    @Resource(name = "taskSignInServiceImpl")
    TaskSignInService taskSignInService;

    @Resource(name = "taskSignInPersonCourseServiceImpl")
    TaskSignInPersonCourseService taskSignInPersonCourseService;

    @PostMapping("/addHomework")
    public Result addHomework(@RequestBody Homework homeworkInfo)
    {
        //Integer course_id=homeworkInfo.getClass_id();
        //isValid(course_id);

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

    @PostMapping("/addSignIn")
    public Result addSignIn(@RequestBody TaskSignIn taskSignInInfo)
    {

        taskSignInService.insertTaskSignIn(taskSignInInfo);
        System.out.println(taskSignInInfo);
        return  Result.success(taskSignInInfo);
    }

    @GetMapping("/getSignInList")
    public Result getSignInList(@RequestParam Integer course_id)
    {
        List<TaskSignIn> taskSignInList=taskSignInService.selectTaskSignInByCourse_id(course_id);
        return  Result.success(taskSignInList);
    }

    @PostMapping("/getStuSignInList")
    public Result getStuSignInList(@RequestBody TaskSignIn taskSignInInfo)
    {

        Integer course_id=taskSignInInfo.getCourse_id();
        Integer taskSign_id=taskSignInInfo.getId();
        List<PersonCourse> personCourseList=personCourseService.selectAllByCourse_id(course_id);
        for(int i=0;i<=personCourseList.size()-1;i++)
        {
            String person_id=personCourseList.get(i).getPerson_id();
            if(taskSignInPersonCourseService.selectByIds(person_id,course_id,taskSign_id)!=null)
                personCourseList.get(i).setStatus(1);

        }//先选择所有 报这个给课的学生，再在签到表中查，存在 为1 不存在为 0
        return  Result.success(personCourseList);
    }

    @PostMapping("/getStuHasSignInList")
    public Result getStuHasSignInList(@RequestBody TaskSignIn taskSignInInfo)
    {
        //已经签到的
        Integer course_id=taskSignInInfo.getCourse_id();
        Integer taskSign_id=taskSignInInfo.getId();
        List<TaskSignInPersonCourse> taskSignInPersonCourses=taskSignInPersonCourseService.selectHasDoSignInStu(course_id,taskSign_id);
        return  Result.success(taskSignInPersonCourses);
    }

    @PostMapping("/getStuNoSignInList")
    public Result getStuNoSignInList(@RequestBody TaskSignIn taskSignInInfo)
    {
        //没有签到的
        Integer course_id=taskSignInInfo.getCourse_id();
        Integer taskSign_id=taskSignInInfo.getId();
        List<PersonCourse> personCourseList=personCourseService.selectAllByCourse_id(course_id);
        List<PersonCourse> personCourseList1=new ArrayList<>();
        for(int i=0;i<=personCourseList.size()-1;i++)
        {
            String person_id=personCourseList.get(i).getPerson_id();
            if(taskSignInPersonCourseService.selectByIds(person_id,course_id,taskSign_id)==null)
                personCourseList1.add(personCourseList.get(i));

        }//先选择所有 报这个给课的学生，再在签到表中查，存在 为1 不存在为 0

        return Result.success(personCourseList1);
    }






}
