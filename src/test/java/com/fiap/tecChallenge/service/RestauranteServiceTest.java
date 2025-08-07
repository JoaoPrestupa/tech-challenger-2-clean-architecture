package com.fiap.tecChallenge.service;

import com.fiap.tecChallenge.dtos.SaveRestauranteRecordDto;
import com.fiap.tecChallenge.dtos.UpdateRestauranteRecordDto;
import com.fiap.tecChallenge.entity.Restaurante;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.repositories.RestauranteRepository;
import com.fiap.tecChallenge.repositories.UsuarioRepository;
import com.fiap.tecChallenge.services.RestauranteService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
class RestauranteServiceTest {

    @Autowired
    private RestauranteService restauranteService;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        // Cria um usuário para associar ao restaurante
        usuario = new Usuario();
        usuario.setNome("Admin");
        usuario.setEmail("admin@email.com");
        usuario.setSenha("123");
        usuario = usuarioRepository.save(usuario);
    }

    @Test
    void deveSalvarRestaurante() {
        SaveRestauranteRecordDto dto = new SaveRestauranteRecordDto(
                "Pizza Planet",
                "Rua X, 123",
                "Italiana",
                LocalTime.of(18, 0),
                usuario.getId()
        );

        Restaurante restaurante = restauranteService.save(dto);

        assertNotNull(restaurante.getId());
        assertEquals("Pizza Planet", restaurante.getNome());
    }

    @Test
    void deveBuscarRestaurantePorId() {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome("Sushi Bar");
        restaurante.setEndereco("Av. Central, 456");
        restaurante.setTipoCozinha("Japonesa");
        restaurante.setHorarioFuncionamento(LocalTime.of(12, 0));
        restaurante.setUsuario(usuario);
        restaurante = restauranteRepository.save(restaurante);

        Restaurante resultado = restauranteService.findById(restaurante.getId());

        assertEquals("Sushi Bar", resultado.getNome());
    }

    @Test
    void deveAtualizarRestaurante() {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome("Rest antigo");
        restaurante.setEndereco("Rua A");
        restaurante.setTipoCozinha("Brasileira");
        restaurante.setHorarioFuncionamento(LocalTime.of(10, 0));
        restaurante.setUsuario(usuario);
        restaurante = restauranteRepository.save(restaurante);

        UpdateRestauranteRecordDto dto = new UpdateRestauranteRecordDto(
                restaurante.getId(),
                "Novo Nome",
                restaurante.getEndereco(),
                restaurante.getTipoCozinha(),
                restaurante.getHorarioFuncionamento(),
                usuario.getId()
        );

        restauranteService.update(dto);

        Restaurante atualizado = restauranteRepository.findById(restaurante.getId()).orElseThrow();
        assertEquals("Novo Nome", atualizado.getNome());
    }

    @Test
    void deveDeletarRestaurante() {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome("Rest deletável");
        restaurante.setEndereco("Rua delete");
        restaurante.setTipoCozinha("Fast Food");
        restaurante.setHorarioFuncionamento(LocalTime.of(11, 0));
        restaurante.setUsuario(usuario);
        restaurante = restauranteRepository.save(restaurante);

        restauranteService.delete(restaurante.getId());

        assertFalse(restauranteRepository.existsById(restaurante.getId()));
    }
}
