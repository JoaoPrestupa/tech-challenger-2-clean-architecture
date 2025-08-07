package com.fiap.tecChallenge.service;

import com.fiap.tecChallenge.dtos.UpdateUsuarioRecordDto;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.repositories.TipoUsuarioRepository;
import com.fiap.tecChallenge.repositories.UsuarioRepository;
import com.fiap.tecChallenge.services.UsuarioService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

import static org.hibernate.validator.internal.util.Contracts.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
public class UsuarioTest {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    private TipoUsuario tipoUsuario;

    @BeforeEach
    void setUp() {
        tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Dono Restaurante");
        tipoUsuario = tipoUsuarioRepository.save(tipoUsuario);
    }

    @Test
    void deveSalvarUsuario() {
        Usuario user = new Usuario();
        user.setNome("Henrique");
        user.setEmail("henrique@example.com");
        user.setSenha("123");
        user.setTipoUsuario(tipoUsuario);

        Usuario salvo = usuarioRepository.save(user);

        assertNotNull(salvo.getId(), "ID deveria ter sido gerado");
        assertEquals("Henrique", salvo.getNome());
        assertEquals("henrique@example.com", salvo.getEmail());
    }

    @Test
    void deveBuscarUsuarioPeloId() {
        Usuario user = new Usuario();
        user.setNome("Pedro");
        user.setEmail("pedro@example.com");
        user.setSenha("456");
        user.setTipoUsuario(tipoUsuario);

        Usuario salvo = usuarioRepository.save(user);
        Optional<Usuario> usuario = usuarioRepository.findById(salvo.getId());

        assertTrue(usuario.isPresent());
        assertEquals("Pedro", usuario.get().getNome());
    }

    @Test
    void deveAlterarUsuarioPeloId() {
        Usuario user = new Usuario();
        user.setNome("Henrique");
        user.setEmail("henrique@example.com");
        user.setSenha("123");
        user.setTipoUsuario(tipoUsuario);

        Usuario salvo = usuarioRepository.save(user);

        UpdateUsuarioRecordDto dto = new UpdateUsuarioRecordDto(
                salvo.getId(),
                "Pedro",
                "pedro@example.com",
                "456",
                salvo.getTipoUsuario()

        );

        usuarioService.update(dto);
        Usuario atualizado = usuarioRepository.findById(salvo.getId()).get();

        assertEquals("Pedro", atualizado.getNome());
        assertEquals("pedro@example.com", atualizado.getEmail());
        assertEquals("456", atualizado.getSenha());
    }

    @Test
    void deveDeletarUsuarioPeloId() {
        Usuario user = new Usuario();
        user.setNome("Henrique");
        user.setEmail("henrique@example.com");
        user.setSenha("123");
        user.setTipoUsuario(tipoUsuario);

        Usuario salvo = usuarioRepository.save(user);

        usuarioService.delete(salvo.getId());
        Optional<Usuario> usuario = usuarioRepository.findById(salvo.getId());

        assertTrue(usuario.isEmpty(), "Usuário deveria ter sido deletado");
    }


}
