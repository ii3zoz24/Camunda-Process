package com.example.demo.config;

import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.spring.SpringProcessEngineConfiguration;
import org.camunda.bpm.engine.impl.cfg.SpringBeanFactoryProxyMap;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class CamundaConfig {

    private final ApplicationContext context;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @org.springframework.context.event.EventListener(org.camunda.bpm.spring.boot.starter.event.PostDeployEvent.class)
    public void injectBeans() {
        SpringProcessEngineConfiguration config =
                context.getBean(SpringProcessEngineConfiguration.class);

        Map<Object, Object> beans = new HashMap<>();
        beans.put("userRepository", userRepository);
        beans.put("taskRepository", taskRepository);

        beans.putAll(config.getBeans());

        config.setBeans(new SpringBeanFactoryProxyMap((BeanFactory) context));
        config.getBeans().putAll(beans);
    }
}