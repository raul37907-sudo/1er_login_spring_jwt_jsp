package com.omar.login.persistencia;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "login")
public class EntityUser {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;  // id de la  tabla en la  base  de datos
    
@Column(nullable = false, unique = true)
private String mail;

@Column(nullable = false)
private String password;

private String rol ;

}
