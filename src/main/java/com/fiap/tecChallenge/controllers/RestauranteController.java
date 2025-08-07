package com.fiap.tecChallenge.controllers;

import com.fiap.tecChallenge.dtos.SaveRestauranteRecordDto;
import com.fiap.tecChallenge.dtos.UpdateRestauranteRecordDto;
import com.fiap.tecChallenge.entity.Restaurante;
import com.fiap.tecChallenge.services.RestauranteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/restaurante")
@Tag(name = "Restaurante", description = "Controller para crud restaurante")
public class RestauranteController {

    private final RestauranteService restauranteService;

    public RestauranteController(RestauranteService restauranteService) {
        this.restauranteService = restauranteService;
    }

    @PostMapping
    public ResponseEntity<Restaurante> save(@RequestBody SaveRestauranteRecordDto input){
        return ResponseEntity.status(HttpStatus.CREATED).body(restauranteService.save(input));
    }

    @GetMapping
    public ResponseEntity<List<Restaurante>> findAll(){
        return ResponseEntity.ok(restauranteService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurante> findById(@PathVariable UUID id){
        return ResponseEntity.ok(restauranteService.findById(id));
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody UpdateRestauranteRecordDto input){
        restauranteService.update(input);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        restauranteService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
