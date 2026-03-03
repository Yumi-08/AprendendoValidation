package com.projetoAprendendoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoAprendendoValidation.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}
