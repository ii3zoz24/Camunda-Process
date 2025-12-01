package com.example.demo.handler;

import com.example.demo.enums.Role;
import com.example.demo.handler.interfaces.BaseHandler;
import com.example.demo.singleton.DatabaseConnection;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

import static com.example.demo.controller.RoleController.user;

@Component
@Slf4j
public class GeneralHandler extends BaseHandler {
    public GeneralHandler(DatabaseConnection databaseConnection) {
        super(Role.ALL_ROLES, databaseConnection);
    }

    @Override
    public boolean canHandle(Role role) {
        return List.of(Role.ADMIN, Role.SUPERVISOR, Role.EMPLOYEE).contains(role);
    }

    @Override
    public void preProcess() {
        log.info("preProcess for {}", this.getRole().name());

    }

    @Override
    public void handle() {
        System.out.println("Handled General by " + super.role + ": " + user.getUsername());

    }

    @Override
    public void postProcess() {
        log.info("postProcess for {}", this.getRole().name());

    }
}