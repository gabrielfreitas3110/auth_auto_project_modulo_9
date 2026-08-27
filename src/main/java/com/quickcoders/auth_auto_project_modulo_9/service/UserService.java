package com.quickcoders.auth_auto_project_modulo_9.service;

import com.quickcoders.auth_auto_project_modulo_9.dto.UserRequest;
import com.quickcoders.auth_auto_project_modulo_9.dto.UserRequestUpdate;
import com.quickcoders.auth_auto_project_modulo_9.dto.UserResponse;
import com.quickcoders.auth_auto_project_modulo_9.entity.User;
import com.quickcoders.auth_auto_project_modulo_9.enums.Role;
import com.quickcoders.auth_auto_project_modulo_9.exception.EmailJaCadastradoException;
import com.quickcoders.auth_auto_project_modulo_9.exception.RecursoNaoEncontradoException;
import com.quickcoders.auth_auto_project_modulo_9.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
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
                passwordEncoder.encode(request.senha()),
                Set.of(Role.ROLE_USER)
        );
        return UserResponse.de(repository.save(user));
    }

    @Transactional
    public UserResponse atualizar(Long id, UserRequestUpdate request) {
        User user = buscarEntidade(id);

        boolean emailMudou = !user.getEmail().equalsIgnoreCase(request.email());
        if (emailMudou && repository.existsByEmail(request.email())) {
            throw new EmailJaCadastradoException(request.email());
        }
        Role role = Role.valueOf(request.role());

        user.setNome(request.nome());
        user.setEmail(request.email());
        user.setSenha(passwordEncoder.encode(request.senha()));
        user.setRoles(Set.of(role));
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

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado: " + username));
    }
}
