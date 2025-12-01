package com.example.demo.dto;

import com.example.demo.enums.Role;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoleRequsetDTO {

    @NotNull
    private String username;
}
