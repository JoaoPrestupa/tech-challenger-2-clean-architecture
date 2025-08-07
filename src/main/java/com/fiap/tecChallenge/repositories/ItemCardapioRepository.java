package com.fiap.tecChallenge.repositories;

import com.fiap.tecChallenge.entity.ItemCardapio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ItemCardapioRepository extends JpaRepository<ItemCardapio, UUID> {
}
