package com.example.demo.scheduler;

import com.example.demo.controller.ProcessController;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class CamundaScheduler {
    private final ProcessController processController;

    @Scheduled(fixedRate = 60000 * 5)
    @SchedulerLock(name = "startCamundaByScheduler", lockAtMostFor = "10m", lockAtLeastFor = "5m")
    public void startCamundaProcess(){
        processController.start();
        log.info("Camunda process started automatically at {}", new java.util.Date());
    }
}
