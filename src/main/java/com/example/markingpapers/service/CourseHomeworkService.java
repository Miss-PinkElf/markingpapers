package com.example.markingpapers.service;

import com.example.markingpapers.pojo.CourseHomeWork;

public interface CourseHomeworkService {

    public CourseHomeWork queryMySelfHomework(CourseHomeWork courseHomeWork);

    public void insertOne(CourseHomeWork courseHomeWork);

    public void updateOne(CourseHomeWork courseHomeWork);
}
