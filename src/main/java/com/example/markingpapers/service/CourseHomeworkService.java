package com.example.markingpapers.service;

import com.example.markingpapers.pojo.CourseHomeWork;

public interface CourseHomeworkService {

    public CourseHomeWork queryMySelfHomework(CourseHomeWork courseHomeWork);

    public void insertOne(CourseHomeWork courseHomeWork);

    public void updateOne(CourseHomeWork courseHomeWork);

    public CourseHomeWork selectAllByCourse_idAndHomework_id(Integer course_id,Integer homework_id,String person_id);
}
