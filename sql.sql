# 老师添加作业
# 哪个班级的哪个作业
create table homeworkList
(
    id         integer primary key auto_increment,
    class_id   integer(20),
    title      varchar(50),
    content    varchar(500),
    begin_time DATETIME,
    end_time   DATETIME,
    status INTEGER
);

# 知道 是谁 上了什么课 是加入这门课还是管理这门课
create table person_course(

    person_id varchar(20),
    course_id INTEGER primary key auto_increment,
    course_name varchar(30),
    status INTEGER,
    imageSrc varchar(50) comment '多余的？？'

);
# 知道 是谁 交了哪个班的什么作业
create table course_homework(
    id integer primary key auto_increment,
    homework_id INTEGER,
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
    imgSrc varchar(50),
    status INTEGER
);

# 课程表
create table courseList(
    id INTEGER primary key auto_increment,
    course_name varchar(20),
    person_id varchar(20)

);


DELIMITER //

CREATE TRIGGER validate_email_before_insert
    BEFORE INSERT ON markingpapers.person
    FOR EACH ROW
BEGIN
    IF NOT (NEW.email REGEXP '^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}$') THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Invalid email address';
    END IF;
END //

DELIMITER ;

ALTER TABLE person_course
    ADD CONSTRAINT chk_status CHECK (status IN (0, 1));

ALTER TABLE homeworklist
    ADD CONSTRAINT chk_time CHECK (begin_time <= end_time);







