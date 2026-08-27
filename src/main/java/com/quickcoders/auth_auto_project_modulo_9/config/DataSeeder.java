package com.quickcoders.auth_auto_project_modulo_9.config;

import com.quickcoders.auth_auto_project_modulo_9.entity.User;
import com.quickcoders.auth_auto_project_modulo_9.enums.Role;
import com.quickcoders.auth_auto_project_modulo_9.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

/**
 * Cria dois usuarios na primeira execucao, para a aula ja comecar com
 * dados prontos. So insere se a tabela estiver vazia, entao pode rodar
 * a aplicacao quantas vezes quiser sem duplicar.
 *
 * AULA: quando entrar o PasswordEncoder, as senhas daqui precisam ser
 * codificadas tambem, senao o login falha silenciosamente.
 */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsuarios(UserRepository repository, PasswordEncoder encoder) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new User(
                    "Admin",
                    "admin@quickcoders.com",
                    encoder.encode("admin123"),
                    Set.of(Role.ROLE_ADMIN)));

            repository.save(new User(
                    "Usuario Comum",
                    "user@quickcoders.com",
                    encoder.encode("user1234"),
                    Set.of(Role.ROLE_USER)));
        };
    }
}
