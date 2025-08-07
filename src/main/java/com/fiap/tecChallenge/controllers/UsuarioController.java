package com.fiap.tecChallenge.controllers;

import com.fiap.tecChallenge.dtos.SaveUsuarioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateUsuarioRecordDto;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.services.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/usuario")
@Tag(name = "Usuario", description = "Controller para crud de usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<Usuario> save(@RequestBody SaveUsuarioRecordDto input){
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.save(input));
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> findAll(){
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> findById(@PathVariable UUID id){
        return ResponseEntity.ok(usuarioService.findById(id));
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody UpdateUsuarioRecordDto input){
        usuarioService.update(input);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
