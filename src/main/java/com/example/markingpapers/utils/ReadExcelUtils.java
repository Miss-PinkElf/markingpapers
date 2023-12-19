package com.example.markingpapers.utils;

import com.example.markingpapers.mapper.PersonCourseMapper;
import com.example.markingpapers.pojo.PersonCourse;
import com.example.markingpapers.service.PersonCourseService;
import com.example.markingpapers.service.impl.PersonCourseServiceImpl;
import jakarta.annotation.Resource;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Component
public class ReadExcelUtils {



    private static PersonCourseService personCourseService;

    @Autowired
    public void setPersonCourseService(PersonCourseService service) {
        ReadExcelUtils.personCourseService = service;
    }
    public static void importStuFormExcel(Integer course_id,String FilePath,String course_name) throws FileNotFoundException {

        Map<String, Integer> statusMap=new HashMap<>();
        statusMap.put("老师",1);
        statusMap.put("学生",0);
        //List<PersonCourse> courses = new ArrayList<>();
        /*
            这里，FileInputStream和Workbook（在这个例子中为XSSFWorkbook）都是在try语句中声明的资源。当控制离开try块时，
            无论是由于正常执行完成还是由于异常，
            这两个资源都会被自动关闭。
            这意味着您不需要在finally块中显式关闭它们。
        * */
        try (

                FileInputStream inputStream = new FileInputStream(new File(FilePath));

                Workbook workbook = WorkbookFactory.create(inputStream)
        ) {

            Sheet firstSheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();
            boolean skipTitle = true;

            for (Row nextRow : firstSheet)
            {
                if (skipTitle) {
                    // 跳过标题行
                    skipTitle = false;
                    continue;
                }
                String [] temp=new String[5];
                int i=0;
                for(Cell cell:nextRow)
                    temp[i++]=formatter.formatCellValue(cell);

                if(temp[0]==null||temp[1]==null||temp[2]==null)
                    continue;

                String personId = temp[0];
                String personName = temp[1];
                Integer status = statusMap.get(temp[2]);

                PersonCourse course = new PersonCourse(course_id, personId, personName, course_name, status);
                System.out.println("-----"+course);
                personCourseService.joinCourse(course);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    }



