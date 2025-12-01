package com.example.demo.handler;

import com.example.demo.enums.Role;
import com.example.demo.handler.interfaces.BaseHandler;
import com.example.demo.singleton.DatabaseConnection;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static com.example.demo.controller.RoleController.user;

@Component
@Slf4j
public class SupervisorHandler extends BaseHandler {


    public SupervisorHandler(DatabaseConnection databaseConnection) {
        super(Role.SUPERVISOR, databaseConnection);
    }

    @Override
    public void preProcess() {
        log.info("preProcess for {}", this.getRole().name());
    }

    @Override
    public void handle() {
        System.out.println("Handled by " + super.role + ": " + user.getUsername());
        databaseConnection.save("Handled by " + super.role + ": " + user.getUsername());

    }

    @Override
    public void postProcess() {
        log.info("postProcess for {}", this.getRole().name());

    }
}