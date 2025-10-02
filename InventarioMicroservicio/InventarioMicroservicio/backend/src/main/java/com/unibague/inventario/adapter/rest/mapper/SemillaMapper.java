package com.unibague.inventario.adapter.rest.mapper;

import com.unibague.inventario.adapter.rest.dto.SemillaRequest;
import com.unibague.inventario.adapter.rest.dto.SemillaResponse;
import com.unibague.inventario.domain.model.Semilla;

/**
 * Clase mapper para convertir entre entidades de dominio y DTOs de la capa REST.
 */
public class SemillaMapper {

    public static Semilla toDomain(SemillaRequest request) {
        return new Semilla(
                request.getCodigo(),
                request.getNombre(),
                request.getPrecio(),
                request.getStock(),
                request.getTipoSemilla(),
                request.getPorcentajeGerminacion(),
                request.getFechaIngreso(),
                request.getProveedorNit()
        );
    }

    public static SemillaResponse toResponse(Semilla semilla) {
        SemillaResponse response = new SemillaResponse();
        response.setCodigo(semilla.getCodigo());
        response.setNombre(semilla.getNombre());
        response.setPrecio(semilla.getPrecio());
        response.setStock(semilla.getStock());
        response.setTipoSemilla(semilla.getTipoSemilla());
        response.setPorcentajeGerminacion(semilla.getPorcentajeGerminacion());
        response.setFechaIngreso(semilla.getFechaIngreso());
        response.setProveedorNit(semilla.getProveedorNit());
        return response;
    }
}