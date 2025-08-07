package com.fiap.tecChallenge.services;

import com.fiap.tecChallenge.dtos.SaveRestauranteRecordDto;
import com.fiap.tecChallenge.dtos.UpdateRestauranteRecordDto;
import com.fiap.tecChallenge.entity.Restaurante;
import com.fiap.tecChallenge.entity.Usuario;
import com.fiap.tecChallenge.repositories.RestauranteRepository;
import com.fiap.tecChallenge.repositories.UsuarioRepository;
import com.fiap.tecChallenge.services.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RestauranteService {

    private final RestauranteRepository restauranteRepository;
    private final UsuarioRepository usuarioRepository;

    public RestauranteService(RestauranteRepository restauranteRepository, UsuarioRepository usuarioRepository) {
        this.restauranteRepository = restauranteRepository;
        this.usuarioRepository = usuarioRepository;
    }




    public Restaurante save(SaveRestauranteRecordDto input) {
        Usuario usuario = usuarioRepository.findById(input.usuarioId()).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
        Restaurante restaurante = new Restaurante();
        restaurante.setNome(input.nome());
        restaurante.setEndereco(input.endereco());
        restaurante.setTipoCozinha(input.tipoCozinha());
        restaurante.setHorarioFuncionamento(input.horarioFuncionamento());
        restaurante.setUsuario(usuario);
        return restauranteRepository.save(restaurante);

    }

    public List<Restaurante> findAll() {
        return restauranteRepository.findAll();
    }

    public Restaurante findById(UUID id) {
        return restauranteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado"));
    }

    @Transactional
    public void update(UpdateRestauranteRecordDto input) {
        Restaurante restaurante = restauranteRepository.findById(input.id()).orElseThrow(() -> new ResourceNotFoundException("Restaurante não encontrado"));
        restaurante.setNome(input.nome());
        restaurante.setEndereco(input.endereco());
        restaurante.setTipoCozinha(input.tipoCozinha());
        restaurante.setHorarioFuncionamento(input.horarioFuncionamento());
        if(input.usuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(input.usuarioId()).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
            restaurante.setUsuario(usuario);
        }
        restauranteRepository.save(restaurante);
    }

    public void delete(UUID id) {
      var restaurante = restauranteRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
      restauranteRepository.delete(restaurante);
    }
}
