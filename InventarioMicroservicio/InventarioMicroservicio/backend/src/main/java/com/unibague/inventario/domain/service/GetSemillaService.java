package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.SemillaNotFoundException;
import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;

/**
 * Caso de uso para obtener una semilla por código.
 */
import org.springframework.stereotype.Service;

@Service
public class GetSemillaService {

    private final SemillaRepository repository;

    public GetSemillaService(SemillaRepository repository) {
        this.repository = repository;
    }

    public Semilla execute(String codigo) {
        return repository.findByCodigo(codigo)
                .orElseThrow(() -> new SemillaNotFoundException(codigo));
    }
}