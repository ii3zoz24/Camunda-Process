package com.example.demo.service;

import com.example.demo.handler.interfaces.BaseHandler;
import com.example.demo.model.RoleEntity;
import com.example.demo.model.User;
import com.example.demo.enums.Role;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleChainService {

    private final List<BaseHandler> handlers;


    public List<Role> process(User user) {
        List<Role> roles = user.getRoles().stream().map(RoleEntity::getName).toList();
       List<BaseHandler> finalHandlers = new ArrayList<>();
       List<Role> processedHandlers = new ArrayList<>();
        roles.forEach(role -> {
            handlers.forEach(handler -> {
                if (handler.canHandle(role) && !finalHandlers.contains(handler)) {
                    handler.process();
                    finalHandlers.add(handler);
                    processedHandlers.add(handler.getRole());
                }
            });
        });
     return processedHandlers;
    }
}