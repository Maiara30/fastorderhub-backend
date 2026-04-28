package com.fastorderhub.infrastructure.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedDefaultUsers(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        return args -> {
            upsertUser(jdbcTemplate, passwordEncoder,
                    "Admin", "admin@fastorderhub.com", "123456", "ADMIN");

            upsertUser(jdbcTemplate, passwordEncoder,
                    "Gerente", "gerente@fastorderhub.com", "123456", "GERENTE");

            upsertUser(jdbcTemplate, passwordEncoder,
                    "Atendente", "atendente@fastorderhub.com", "123456", "ATENDENTE");

            upsertUser(jdbcTemplate, passwordEncoder,
                    "Cozinha", "cozinha@fastorderhub.com", "123456", "COZINHA");

            upsertUser(jdbcTemplate, passwordEncoder,
                    "Cliente", "cliente@fastorderhub.com", "123456", "CLIENTE");
        };
    }

    private void upsertUser(JdbcTemplate jdbcTemplate,
                            PasswordEncoder passwordEncoder,
                            String nome,
                            String email,
                            String senha,
                            String perfil) {

        Integer count = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM users WHERE email = ?",
                Integer.class,
                email
        );

        String senhaHash = passwordEncoder.encode(senha);

        if (count != null && count > 0) {
            jdbcTemplate.update("""
                    UPDATE users
                    SET nome = ?,
                        senha_hash = ?,
                        perfil = ?,
                        ativo = 1,
                        updated_at = NOW()
                    WHERE email = ?
                    """,
                    nome, senhaHash, perfil, email
            );
        } else {
            jdbcTemplate.update("""
                    INSERT INTO users
                    (nome, email, senha_hash, perfil, ativo, created_at, updated_at)
                    VALUES (?, ?, ?, ?, 1, NOW(), NOW())
                    """,
                    nome, email, senhaHash, perfil
            );
        }
    }
}