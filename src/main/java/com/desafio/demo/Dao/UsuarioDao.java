package com.desafio.demo.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.desafio.demo.Model.Usuario;

@Repository
public interface UsuarioDao extends JpaRepository<Usuario, Integer> {
    Usuario findByEmail(String email);
}
