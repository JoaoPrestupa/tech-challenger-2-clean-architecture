package com.fiap.tecChallenge.services;

import com.fiap.tecChallenge.dtos.SaveItemCardapioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateItemCardapioRecordDto;
import com.fiap.tecChallenge.entity.ItemCardapio;
import com.fiap.tecChallenge.entity.Restaurante;
import com.fiap.tecChallenge.repositories.ItemCardapioRepository;
import com.fiap.tecChallenge.repositories.RestauranteRepository;
import com.fiap.tecChallenge.services.exception.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ItemCardapioService {

    private final ItemCardapioRepository itemCardapioRepository;
    private final RestauranteRepository restauranteRepository;

    public ItemCardapioService(ItemCardapioRepository itemCardapioRepository, RestauranteRepository restauranteRepository) {
        this.itemCardapioRepository = itemCardapioRepository;
        this.restauranteRepository = restauranteRepository;
    }

    public ItemCardapio save(SaveItemCardapioRecordDto input) {

        Restaurante  restaurante = restauranteRepository.findById(input.restauranteId()).orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado"));


        ItemCardapio itemCardapio = new ItemCardapio();
        itemCardapio.setNome(input.nome());
        itemCardapio.setDescricao(input.descricao());
        itemCardapio.setPreco(input.preco());
        itemCardapio.setDisponivelSomenteNoLocal(input.disponivelSomenteNoLocal());
        itemCardapio.setFotoCaminho(input.fotoCaminho());
        itemCardapio.setRestaurante(restaurante);
       return itemCardapioRepository.save(itemCardapio);

    }

    public List<ItemCardapio> findAll() {
        return itemCardapioRepository.findAll();
    }

    public ItemCardapio findById(UUID id) {
        return itemCardapioRepository.findById(id).orElseThrow(() ->new ResourceNotFoundException("Item não encontrado"));
    }

    @Transactional
    public void update(UpdateItemCardapioRecordDto input) {
        ItemCardapio item = itemCardapioRepository.findById(input.id())
                .orElseThrow(() -> new ResourceNotFoundException("Item do cardápio não encontrado"));

        Restaurante restaurante = restauranteRepository.findById(input.restauranteId())
                .orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado"));

        item.setNome(input.nome());
        item.setDescricao(input.descricao());
        item.setPreco(input.preco());
        item.setDisponivelSomenteNoLocal(input.disponivelSomenteNoLocal());
        item.setFotoCaminho(input.fotoCaminho());
        item.setRestaurante(restaurante);

        itemCardapioRepository.save(item);

    }

    public void delete(UUID id) {
        var itemCardapio = itemCardapioRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Item não encontrado"));
        itemCardapioRepository.delete(itemCardapio);
    }
}
