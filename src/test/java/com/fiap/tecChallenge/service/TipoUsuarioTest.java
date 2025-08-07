package com.fiap.tecChallenge.service;

import com.fiap.tecChallenge.dtos.UpdateTipoUsuarioRecordDto;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.repositories.TipoUsuarioRepository;
import com.fiap.tecChallenge.services.TipoUsuarioService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
public class TipoUsuarioTest {

    @Autowired
    private TipoUsuarioService tipoUsuarioService;

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    @BeforeEach
    void setUp() {
        // Nada por enquanto
    }

    @Test
    void deveSalvarTipoUsuario() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Carlos");
        TipoUsuario salvo = tipoUsuarioRepository.save(tipoUsuario);
        System.out.println("Salvou com ID: " + tipoUsuario.getId());
        assertNotNull(salvo.getId());
        assertEquals("Carlos", salvo.getNome());
    }

    @Test
    void deveBuscarTipoUsuarioPorId() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Pedro");
        tipoUsuario = tipoUsuarioRepository.save(tipoUsuario);

        Optional<TipoUsuario> tipoUsuarioBuscado = tipoUsuarioRepository.findById(tipoUsuario.getId());

        assertTrue(tipoUsuarioBuscado.isPresent());
        assertEquals("Pedro", tipoUsuarioBuscado.get().getNome());
    }

    @Test
    void deveAlterarTipoUsuario() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Pedro");
        tipoUsuario = tipoUsuarioRepository.save(tipoUsuario);

        UpdateTipoUsuarioRecordDto dto = new UpdateTipoUsuarioRecordDto(
                tipoUsuario.getId(),
                "João"
        );

        tipoUsuarioService.update(dto);
        TipoUsuario atualizado = tipoUsuarioRepository.findById(tipoUsuario.getId()).get();

        assertEquals("João", atualizado.getNome());
    }

    @Test
    void deveDeletarTipoUsuario() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Pedro");
        tipoUsuario = tipoUsuarioRepository.save(tipoUsuario);

        tipoUsuarioRepository.deleteById(tipoUsuario.getId());

        Optional<TipoUsuario> resultado = tipoUsuarioRepository.findById(tipoUsuario.getId());
        assertTrue(resultado.isEmpty());
    }
}
