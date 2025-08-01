package com.app.payb.payb.service;

import org.springframework.stereotype.Service;

import com.app.payb.payb.model.Comercio;
import com.app.payb.payb.repository.ComercioRepository;

@Service
public class ComercioService {
    private final ComercioRepository comercioRepository;

    public ComercioService(ComercioRepository comercioRepository){
        this.comercioRepository = comercioRepository;
    }

    public Comercio obtenerPorId(Long id){
        return comercioRepository.findById(id).orElseThrow(() -> new RuntimeException("Comercio no encontrado"));
    }
}
