package com.smartflow.controller;

import com.smartflow.dto.UserRequestDTO;
import com.smartflow.dto.UserResponseDTO;
import com.smartflow.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserResponseDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public UserResponseDTO salvar(@RequestBody UserRequestDTO dto) {
        return service.salvar(dto);
    }
}