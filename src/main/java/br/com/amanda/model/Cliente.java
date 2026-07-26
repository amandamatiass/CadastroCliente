package br.com.amanda.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "cliente")
public class Cliente extends PanacheEntity {

    @NotBlank(message = "O nome é obrigatório")
    @Column(name = "nome", nullable = false, length = 150)
    public String nome;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "E-mail inválido")
    @Column(name = "email", nullable = false, unique = true, length = 150)
    public String email;

    @Column(name = "telefone", length = 11)
    public String telefone;

}
