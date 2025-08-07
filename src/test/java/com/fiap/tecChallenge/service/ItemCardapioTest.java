package com.fiap.tecChallenge.service;



import com.fiap.tecChallenge.entity.ItemCardapio;
import com.fiap.tecChallenge.entity.Restaurante;
import com.fiap.tecChallenge.entity.TipoUsuario;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.repositories.ItemCardapioRepository;
import com.fiap.tecChallenge.repositories.RestauranteRepository;
import com.fiap.tecChallenge.repositories.TipoUsuarioRepository;
import com.fiap.tecChallenge.repositories.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;

import jakarta.transaction.Transactional;

import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional
public class ItemCardapioTest {

    @Autowired
    private ItemCardapioRepository itemCardapioRepository;

    @Autowired
    private RestauranteRepository restauranteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    private Restaurante restaurante;

    private Usuario usuario;


    @BeforeEach
    void setUp() {
        TipoUsuario tipoUsuario = new TipoUsuario();
        tipoUsuario.setNome("Dono Restaurante");
        tipoUsuarioRepository.save(tipoUsuario);

        usuario = new Usuario();
        usuario.setNome("Henrique");
        usuario.setEmail("henrique@email.com");
        usuario.setSenha("123456");
        usuario.setTipoUsuario(tipoUsuario);
        usuarioRepository.save(usuario);

        restaurante = new Restaurante();
        restaurante.setNome("Restaurante da Esquina");
        restaurante.setEndereco("Rua A, 123");
        restaurante.setTipoCozinha("Italiana");
        restaurante.setHorarioFuncionamento(LocalTime.of(9, 0));
        restaurante.setUsuario(usuario);
        restauranteRepository.save(restaurante);
    }


    @Test
    void deveSalvarItemCardapio() {
        ItemCardapio item = new ItemCardapio();
        item.setNome("Pizza Margherita");
        item.setDescricao("Pizza com molho de tomate e manjericão");
        item.setPreco(39.90);
        item.setDisponivelSomenteNoLocal(true);
        item.setFotoCaminho("caminho/foto.jpg");
        item.setRestaurante(restaurante);

        ItemCardapio salvo = itemCardapioRepository.save(item);

        assertNotNull(salvo.getId());
        assertEquals("Pizza Margherita", salvo.getNome());
        assertEquals(restaurante.getId(), salvo.getRestaurante().getId());
    }

    @Test
    void deveBuscarItemCardapio() {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome("Restaurante Teste");
        restaurante.setEndereco("Rua Exemplo, 123");
        restaurante.setTipoCozinha("Italiana");
        restaurante.setHorarioFuncionamento(LocalTime.of(9, 0));
        restaurante.setUsuario(usuario);
        restauranteRepository.save(restaurante);

        ItemCardapio item = new ItemCardapio();
        item.setNome("Pizza Margherita");
        item.setDescricao("Pizza com molho de tomate, mussarela e manjericão.");
        item.setPreco(45.0);
        item.setDisponivelSomenteNoLocal(false);
        item.setFotoCaminho("caminho/para/imagem.jpg");
        item.setRestaurante(restaurante);
        itemCardapioRepository.save(item);


        Optional<ItemCardapio> itemBuscado = itemCardapioRepository.findById(item.getId());


        assertTrue(itemBuscado.isPresent());
        assertEquals("Pizza Margherita", itemBuscado.get().getNome());
    }

    @Test
    void deveBuscarItemCardapioPorId() {
        Restaurante restaurante = new Restaurante();
        restaurante.setNome("Restaurante Teste");
        restaurante.setEndereco("Rua Exemplo, 123");
        restaurante.setTipoCozinha("Italiana");
        restaurante.setHorarioFuncionamento(LocalTime.of(9, 0));
        restaurante.setUsuario(usuario);
        restauranteRepository.save(restaurante);


        ItemCardapio item = new ItemCardapio();
        item.setNome("Hambúrguer Artesanal");
        item.setDescricao("Pão, carne, queijo e molho especial.");
        item.setPreco(29.90);
        item.setDisponivelSomenteNoLocal(false);
        item.setFotoCaminho("caminho/imagem.jpg");
        item.setRestaurante(restaurante);
        itemCardapioRepository.save(item);


        Optional<ItemCardapio> encontrado = itemCardapioRepository.findById(item.getId());


        assertTrue(encontrado.isPresent());
        assertEquals(item.getNome(), encontrado.get().getNome());
        assertEquals(item.getPreco(), encontrado.get().getPreco());
        assertEquals(item.getDescricao(), encontrado.get().getDescricao());
        assertEquals(item.getFotoCaminho(), encontrado.get().getFotoCaminho());
    }


    @Test
    void deveAtualizarItemCardapio() {
        ItemCardapio item = new ItemCardapio();
        item.setNome("Lasanha");
        item.setDescricao("Lasanha à bolonhesa");
        item.setPreco(34.90);
        item.setDisponivelSomenteNoLocal(false);
        item.setFotoCaminho("/imagens/lasanha.jpg");
        item.setRestaurante(restaurante);

        ItemCardapio salvo = itemCardapioRepository.save(item);

        salvo.setPreco(39.90);
        itemCardapioRepository.save(salvo);

        ItemCardapio atualizado = itemCardapioRepository.findById(salvo.getId()).orElseThrow();
        assertEquals(39.90, atualizado.getPreco());
    }

    @Test
    void deveDeletarItemCardapio() {
        ItemCardapio item = new ItemCardapio();
        item.setNome("Esfiha");
        item.setDescricao("Esfiha de carne");
        item.setPreco(5.00);
        item.setDisponivelSomenteNoLocal(false);
        item.setFotoCaminho("/imagens/esfiha.jpg");
        item.setRestaurante(restaurante);

        ItemCardapio salvo = itemCardapioRepository.save(item);

        itemCardapioRepository.delete(salvo);

        boolean existe = itemCardapioRepository.findById(salvo.getId()).isPresent();
        assertFalse(existe);
    }
}
