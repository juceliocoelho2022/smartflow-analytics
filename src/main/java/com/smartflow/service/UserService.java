package com.smartflow.service;

import com.smartflow.dto.UserRequestDTO;
import com.smartflow.dto.UserResponseDTO;
import com.smartflow.entity.User;
import com.smartflow.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponseDTO> listar() {

        return repository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getNome(),
                        user.getEmail(),
                        user.getPerfil()
                ))
                .toList();
    }

    public UserResponseDTO salvar(UserRequestDTO dto) {

        User user = new User();

        user.setNome(dto.getNome());
        user.setEmail(dto.getEmail());
        user.setSenha(dto.getSenha());
        user.setPerfil(dto.getPerfil());

        User saved = repository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getNome(),
                saved.getEmail(),
                saved.getPerfil()
        );
    }
}