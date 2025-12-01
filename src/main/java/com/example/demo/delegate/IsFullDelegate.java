package com.example.demo.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("ActivityLog")
public class IsFullDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        log.info("All users have 5 or more tasks");
    }
}
