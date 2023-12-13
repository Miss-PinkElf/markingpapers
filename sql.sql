# 老师添加作业
create table homeworkList
(
    id         integer,
    class_id   integer(20),
    title      varchar(50),
    content    varchar(500),
    begin_time DATETIME,
    end_time   DATETIME,
    status INTEGER
);

create table person_course(

    person_id varchar(20),
    course_id INTEGER,
    course_name varchar(30),
    status INTEGER,
    imageSrc varchar(50)

);

create table course_homework(
    id integer ,
    course_id integer,
    person_id varchar(20),
    person_name varchar(10),
    content text,
    score double,
    create_time DATETIME
);

create table  person(
    id varchar(20),
    password varchar(20),
    realName varchar(10),
    school varchar(15),
    college varchar(15),
    real_class varchar(15),
    slogan varchar(30),
    name varchar(20),
    email varchar(20),
    status INTEGER
)


