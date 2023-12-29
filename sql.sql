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




create trigger deleteStu
    before delete on person_course
    for each row
begin
    delete from course_homework where course_homework.course_id=OLD.course_id and course_homework.person_id=OLD.person_id;
end;

#存储过程
DELIMITER //

CREATE PROCEDURE CountNotSubmittedStudents(IN course_id INT, IN homework_id INT, OUT not_submitted_count INT)
BEGIN
    -- 已提交作业的学生人数
    DECLARE submitted_count,stu_sum INT;
    SELECT COUNT(*) INTO submitted_count
    FROM markingpapers.course_homework
    WHERE markingpapers.course_homework.course_id = course_id AND markingpapers.course_homework.homework_id = homework_id;
    -- 班级总人数
    SELECT COUNT(*) INTO stu_sum
    FROM markingpapers.person_course
    WHERE markingpapers.person_course.course_id = course_id;


    -- 计算未交作业的学生人数
    SET not_submitted_count = stu_sum - submitted_count;

END //

DELIMITER ;


DELIMITER //

CREATE PROCEDURE CountSubmittedStudents(IN course_id INT, IN homework_id INT, OUT submit_stu INT)
BEGIN
    -- 已提交作业的学生人数
    DECLARE submitted_count,stu_sum INT;
    SELECT COUNT(*) INTO submitted_count
    FROM markingpapers.course_homework
    WHERE markingpapers.course_homework.course_id = course_id AND markingpapers.course_homework.homework_id = homework_id;

    -- 计算未交作业的学生人数
    SET submit_stu=submitted_count;

END //

DELIMITER ;



CREATE VIEW view_person_course_homework AS
SELECT person_course.person_id,person_course.course_id,content,score,create_time
FROM person_course
         LEFT JOIN course_homework
                   ON person_course.course_id = course_homework.course_id
                       AND person_course.person_id = course_homework.person_id;


 #//签到任务封装
 create table taskSignInList(
    id INTEGER primary key auto_increment,
    title varchar(50),
    course_id integer,
    begin_time DATETIME,
    end_time datetime,
    code varchar(20),
    status integer

 );
# //哪个人在哪一个课程上签了哪一次到
create table  TaskSignInPersonCourse(
    person_id varchar(20),
    person_name varchar(20),
    course_id integer,
    taskSign_id integer,
    status integer,
    create_time datetime
);

