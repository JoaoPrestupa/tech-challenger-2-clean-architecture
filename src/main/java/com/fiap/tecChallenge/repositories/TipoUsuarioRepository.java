package com.fiap.tecChallenge.repositories;

import com.fiap.tecChallenge.entity.TipoUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TipoUsuarioRepository extends JpaRepository<TipoUsuario, UUID> {

    Optional<TipoUsuario> findById(UUID id);

}
