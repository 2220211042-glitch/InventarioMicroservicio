package com.unibague.inventario.domain.service;

import com.unibague.inventario.domain.exception.SemillaNotFoundException;
import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.port.SemillaRepository;

/**
 * Caso de uso para actualizar una semilla existente.
 */
import org.springframework.stereotype.Service;

@Service
public class UpdateSemillaService {

    private final SemillaRepository repository;

    public UpdateSemillaService(SemillaRepository repository) {
        this.repository = repository;
    }

    /**
     * Actualiza los datos de una semilla. Si no existe una semilla con el código
     * indicado se lanza {@link SemillaNotFoundException}.
     *
     * @param semilla semilla con datos actualizados
     * @return la semilla actualizada
     */
    public Semilla execute(Semilla semilla) {
        String codigo = semilla.getCodigo();
        if (!repository.existsByCodigo(codigo)) {
            throw new SemillaNotFoundException(codigo);
        }
        repository.update(semilla);
        return semilla;
    }
}