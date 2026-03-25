package com.rafaelcosta.api_gestao_restaurantes.infrastructure.persistence.tipo_usuario;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Entity
@Setter
@Table(name = "tipos_usuario")
public class TipoUsuarioJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "nome", nullable = false, unique = true, length = 50)
    private String nome;

    public TipoUsuarioJpaEntity() {
    }

}