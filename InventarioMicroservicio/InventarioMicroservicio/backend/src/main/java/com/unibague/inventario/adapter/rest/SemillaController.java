package com.unibague.inventario.adapter.rest;

import com.unibague.inventario.adapter.rest.dto.SemillaRequest;
import com.unibague.inventario.adapter.rest.dto.SemillaResponse;
import com.unibague.inventario.adapter.rest.mapper.SemillaMapper;
import com.unibague.inventario.domain.model.Semilla;
import com.unibague.inventario.domain.service.CreateSemillaService;
import com.unibague.inventario.domain.service.DeleteSemillaService;
import com.unibague.inventario.domain.service.GetSemillaService;
import com.unibague.inventario.domain.service.ListSemillasService;
import com.unibague.inventario.domain.service.UpdateSemillaService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controlador REST que expone el CRUD de Semilla a través de HTTP. Utiliza los
 * casos de uso del dominio para realizar las operaciones y mapea los
 * objetos del dominio a DTOs de entrada y salida.
 */
@RestController
@RequestMapping("/api/v1/semillas")
public class SemillaController {

    private final CreateSemillaService createService;
    private final GetSemillaService getService;
    private final UpdateSemillaService updateService;
    private final DeleteSemillaService deleteService;
    private final ListSemillasService listService;

    public SemillaController(CreateSemillaService createService,
                             GetSemillaService getService,
                             UpdateSemillaService updateService,
                             DeleteSemillaService deleteService,
                             ListSemillasService listService) {
        this.createService = createService;
        this.getService = getService;
        this.updateService = updateService;
        this.deleteService = deleteService;
        this.listService = listService;
    }

    /**
     * Crea una nueva semilla a partir de la solicitud recibida.
     *
     * @param request datos de la nueva semilla
     * @return respuesta con la semilla creada
     */
    @PostMapping
    public ResponseEntity<SemillaResponse> create(@Valid @RequestBody SemillaRequest request) {
        Semilla domain = SemillaMapper.toDomain(request);
        Semilla created = createService.execute(domain);
        SemillaResponse response = SemillaMapper.toResponse(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Devuelve la semilla con el código indicado.
     */
    @GetMapping("/{codigo}")
    public SemillaResponse getByCodigo(@PathVariable String codigo) {
        Semilla semilla = getService.execute(codigo);
        return SemillaMapper.toResponse(semilla);
    }

    /**
     * Actualiza una semilla existente. El código del path debe coincidir con el
     * código de la solicitud. Si no coincide se responde con 400 Bad Request.
     */
    @PutMapping("/{codigo}")
    public SemillaResponse update(@PathVariable String codigo, @Valid @RequestBody SemillaRequest request) {
        if (!codigo.equals(request.getCodigo())) {
            throw new IllegalArgumentException("El código de la ruta no coincide con el del cuerpo de la solicitud");
        }
        Semilla semilla = SemillaMapper.toDomain(request);
        Semilla updated = updateService.execute(semilla);
        return SemillaMapper.toResponse(updated);
    }

    /**
     * Elimina una semilla por su código. Retorna 204 No Content si la operación
     * se realiza con éxito.
     */
    @DeleteMapping("/{codigo}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String codigo) {
        deleteService.execute(codigo);
    }

    /**
     * Lista todas las semillas o aplica filtros según los parámetros
     * especificados: tipo de semilla, porcentaje de germinación mínimo y rango de fechas.
     */
    @GetMapping
    public List<SemillaResponse> list(
            @RequestParam(required = false) String tipo,
            @RequestParam(name = "germinacionMin", required = false) Double germinacionMin,
            @RequestParam(name = "desde", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(name = "hasta", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta
    ) {
        List<Semilla> semillas = listService.execute(tipo, germinacionMin, desde, hasta);
        return semillas.stream().map(SemillaMapper::toResponse).collect(Collectors.toList());
    }
}