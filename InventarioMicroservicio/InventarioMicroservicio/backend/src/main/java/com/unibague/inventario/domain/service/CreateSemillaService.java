package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.SemillaAlreadyExistsException;
import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;

import java.util.Objects;

/**
 * Caso de uso para crear una nueva semilla. Aplica validaciones de negocio
 * simples y delega la persistencia al repositorio.
 */
import org.springframework.stereotype.Service;

@Service
public class CreateSemillaService {

    private final SemillaRepository repository;

    public CreateSemillaService(SemillaRepository repository) {
        this.repository = repository;
    }

    /**
     * Crea una nueva semilla. Si ya existe una semilla con el mismo código
     * se lanza {@link SemillaAlreadyExistsException}.
     *
     * @param semilla semilla a crear
     * @return la semilla creada
     */
    public Semilla execute(Semilla semilla) {
        Objects.requireNonNull(semilla, "La semilla no puede ser null");
        String codigo = semilla.getCodigo();
        if (repository.existsByCodigo(codigo)) {
            throw new SemillaAlreadyExistsException(codigo);
        }
        repository.save(semilla);
        return semilla;
    }
}