package com.quickcoders.auth_auto_project_modulo_9.service;

import com.quickcoders.auth_auto_project_modulo_9.dto.UserRequest;
import com.quickcoders.auth_auto_project_modulo_9.dto.UserResponse;
import com.quickcoders.auth_auto_project_modulo_9.entity.User;
import com.quickcoders.auth_auto_project_modulo_9.exception.EmailJaCadastradoException;
import com.quickcoders.auth_auto_project_modulo_9.exception.RecursoNaoEncontradoException;
import com.quickcoders.auth_auto_project_modulo_9.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> listar() {
        return repository.findAll()
                .stream()
                .map(UserResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public UserResponse buscarPorId(Long id) {
        return UserResponse.de(buscarEntidade(id));
    }

    @Transactional
    public UserResponse criar(UserRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new EmailJaCadastradoException(request.email());
        }
        // AULA: envolver request.senha() no passwordEncoder.encode(...)
        User user = new User(
                request.nome(),
                request.email(),
                request.senha()
        );
        return UserResponse.de(repository.save(user));
    }

    @Transactional
    public UserResponse atualizar(Long id, UserRequest request) {
        User user = buscarEntidade(id);

        boolean emailMudou = !user.getEmail().equalsIgnoreCase(request.email());
        if (emailMudou && repository.existsByEmail(request.email())) {
            throw new EmailJaCadastradoException(request.email());
        }

        user.setNome(request.nome());
        user.setEmail(request.email());
        user.setSenha(request.senha());
        return UserResponse.de(user);
    }

    @Transactional
    public void deletar(Long id) {
        repository.delete(buscarEntidade(id));
    }

    private User buscarEntidade(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario nao encontrado: " + id));
    }
}
