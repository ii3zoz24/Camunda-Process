package com.example.demo.controller;

import com.example.demo.enums.Role;
import com.example.demo.model.User;
import com.example.demo.service.RoleChainService;
import com.example.demo.dto.RoleRequsetDTO;
import com.example.demo.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class RoleController {

    private final UserRepository userRepository;
    private final RoleChainService roleChainService;
    public static User user;


    @PostMapping("/process")
    public ResponseEntity<String> processRole(@RequestBody @Valid RoleRequsetDTO dto) {
         user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<Role> processHandlers = roleChainService.process(user);
        return ResponseEntity.ok("Processed request for " + dto.getUsername()+" by handlers "+processHandlers.toString());
    }
}