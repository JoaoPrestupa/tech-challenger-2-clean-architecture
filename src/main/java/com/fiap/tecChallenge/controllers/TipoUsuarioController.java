package com.fiap.tecChallenge.controllers;

import com.fiap.tecChallenge.dtos.SaveTipoUsuarioRecordDto;
import com.fiap.tecChallenge.dtos.UpdateTipoUsuarioRecordDto;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.services.TipoUsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tipo-usuario")
@Tag(name = "TipoUsuario", description = "Controller para crud tipo_usuario")
public class TipoUsuarioController {

    private final TipoUsuarioService tipoUsuarioService;

    public TipoUsuarioController(TipoUsuarioService tipoUsuarioService){
        this.tipoUsuarioService = tipoUsuarioService;
    }

    @PostMapping
    public ResponseEntity<TipoUsuario> save(@RequestBody SaveTipoUsuarioRecordDto input) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoUsuarioService.save(input));
    }

   @PutMapping
    public ResponseEntity<Void> update(@RequestBody UpdateTipoUsuarioRecordDto input) {
       tipoUsuarioService.update(input);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        tipoUsuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<TipoUsuario>> getAll() {
        return ResponseEntity.ok(tipoUsuarioService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoUsuario> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(tipoUsuarioService.getById(id));
    }
}
