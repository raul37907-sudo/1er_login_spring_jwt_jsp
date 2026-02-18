package com.omar.login;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordTest {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @Test
    void testPassword() {
        String raw = "4123";
        String hash = "$2a$12$f8YqpR2A2T9H1KVi11AHS.zx21.th5iJL6GJBE6pzgM.CfVBvLCNq";
       System.out.println(" \n ,  al parecer  si  sale true la  clave ");
        System.out.println(encoder.matches(raw, hash)); // debería imprimir true
    }
}
