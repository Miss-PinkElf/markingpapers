package com.example.markingpapers.scheduler;

import com.example.markingpapers.mapper.TaskSignInMapper;
import com.example.markingpapers.pojo.TaskSignIn;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class TaskSignInScheduler {


   @Resource(name = "taskSignInMapper")
    TaskSignInMapper taskSignInMapper;

    @Scheduled(cron = "0 * * * * *") // 定时任务执行频率，每分钟执行一次
    public void checkAndUpdateTaskStatus() {
        log.info("执行了");
        List<TaskSignIn> expiredTasks = taskSignInMapper.selectExpiredTaskSign();
        for (TaskSignIn task : expiredTasks) {
            taskSignInMapper.updateTaskStatus(task.getId(), 0);
        }
    }
}
