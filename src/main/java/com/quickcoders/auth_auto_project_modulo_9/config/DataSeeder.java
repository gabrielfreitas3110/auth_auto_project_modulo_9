package com.quickcoders.auth_auto_project_modulo_9.config;

import com.quickcoders.auth_auto_project_modulo_9.entity.User;
import com.quickcoders.auth_auto_project_modulo_9.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
    CommandLineRunner seedUsuarios(UserRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.save(new User("Admin", "admin@quickcoders.com", "admin123"));
            repository.save(new User("Usuario Comum", "user@quickcoders.com", "user1234"));
        };
    }
}
