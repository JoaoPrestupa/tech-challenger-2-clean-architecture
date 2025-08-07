package com.fiap.tecChallenge.controllers;


import com.fiap.tecChallenge.dtos.SaveItemCardapioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateItemCardapioRecordDto;
import com.fiap.tecChallenge.entity.ItemCardapio;
import com.fiap.tecChallenge.services.ItemCardapioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/item-cardapio")
@Tag(name = "ItemCardapio" , description = "Controller para crud item_cardapio")
public class ItemCardapioController {

    private final ItemCardapioService itemCardapioService;

    public ItemCardapioController(ItemCardapioService itemCardapioService){
        this.itemCardapioService = itemCardapioService;
    }

    @PostMapping
    public ResponseEntity<ItemCardapio> save (@RequestBody SaveItemCardapioRecordDto input){
        return ResponseEntity.status(HttpStatus.CREATED).body(itemCardapioService.save(input));
    }

    @GetMapping
    public ResponseEntity<List<ItemCardapio>> findAll(){
        return ResponseEntity.ok(itemCardapioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemCardapio> findById(@PathVariable UUID id){
        return ResponseEntity.ok(itemCardapioService.findById(id));
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody UpdateItemCardapioRecordDto input){
        itemCardapioService.update(input);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        itemCardapioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
