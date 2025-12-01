package com.example.demo.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("ActivityNotDone")
public class NotDoneDelegate implements JavaDelegate {
    @Override
    public void execute(DelegateExecution execution) {
        log.info("Task is Rejected");

    }
}
