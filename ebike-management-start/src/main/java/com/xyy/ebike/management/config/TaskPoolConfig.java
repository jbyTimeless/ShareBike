package com.xyy.ebike.management.config;

import com.xyy.ebike.management.common.utils.Threads;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.*;

/**
 * 异步任务线程池
 *
 * @author wxd
 * @date 2021-8-25 09:38:33
 */
@Configuration
@EnableAsync
public class TaskPoolConfig {

    @Value("${management.thread.corePoolSize:30}")
    private int corePoolSize;

    @Value("${management.thread.maxPoolSize:100}")
    private int maxPoolSize;

    @Value("${management.thread.queueCapacity:1000}")
    private int queueCapacity;

    @Value("${management.upgrade.thread.corePoolSize:30}")
    private int upgradeCorePoolSize;

    @Value("${management.upgrade.thread.corePoolSize:30}")
    private int upgradeMaxPoolSize;

    @Value("${management.upgrade.thread.corePoolSize:30}")
    private int upgradeQueueCapacity;

    @Bean("taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(corePoolSize);
        taskExecutor.setMaxPoolSize(maxPoolSize);
        taskExecutor.setQueueCapacity(queueCapacity);
        taskExecutor.setKeepAliveSeconds(60);
        taskExecutor.setThreadNamePrefix("management-async-task-");
        taskExecutor.setWaitForTasksToCompleteOnShutdown(true);
        taskExecutor.setAwaitTerminationSeconds(60);
        return taskExecutor;
    }

    @Bean("upgradeExecutor")
    public Executor upgradeExecutor(){
        ThreadPoolTaskExecutor taskExecutor = new ThreadPoolTaskExecutor();
        taskExecutor.setCorePoolSize(upgradeCorePoolSize);
        taskExecutor.setMaxPoolSize(upgradeMaxPoolSize);
        taskExecutor.setQueueCapacity(upgradeQueueCapacity);
        taskExecutor.setKeepAliveSeconds(60);
        taskExecutor.setThreadNamePrefix("management-upgrade-task-");
        taskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        taskExecutor.setWaitForTasksToCompleteOnShutdown(true);
        taskExecutor.setAwaitTerminationSeconds(60);
        return taskExecutor;
    }

    /**
     * 执行周期性或定时任务
     */
    @Bean(name = "scheduledExecutorService")
    protected ScheduledExecutorService scheduledExecutorService()
    {
        return new ScheduledThreadPoolExecutor(corePoolSize,
                new BasicThreadFactory.Builder().namingPattern("schedule-pool-%d").daemon(true).build())
        {
            @Override
            protected void afterExecute(Runnable r, Throwable t)
            {
                super.afterExecute(r, t);
                Threads.printException(r,t);
            }
        };
    }

}