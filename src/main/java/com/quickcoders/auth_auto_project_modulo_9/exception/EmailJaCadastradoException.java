package com.quickcoders.auth_auto_project_modulo_9.exception;

public class EmailJaCadastradoException extends RuntimeException {

    public EmailJaCadastradoException(String email) {
        super("Email ja cadastrado: " + email);
    }
}
