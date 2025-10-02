package com.unibague.inventario.adapter.rest.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

/**
 * DTO que representa una solicitud para crear o actualizar una semilla.
 * Utiliza anotaciones de validación de Jakarta Bean Validation para asegurar
 * que los datos recibidos sean correctos. La validación adicional de reglas
 * de negocio se aplica en la capa de dominio.
 */
public class SemillaRequest {

    @NotBlank(message = "El código es obligatorio")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @Positive(message = "El precio debe ser positivo")
    private double precio;

    @Min(value = 0, message = "El stock no puede ser negativo")
    private int stock;

    @NotBlank(message = "El tipo de semilla es obligatorio")
    private String tipoSemilla;

    @DecimalMin(value = "0.0", inclusive = true, message = "La germinación no puede ser negativa")
    @DecimalMax(value = "100.0", inclusive = true, message = "La germinación no puede superar 100")
    private double porcentajeGerminacion;

    @NotNull(message = "La fecha de ingreso es obligatoria")
    private LocalDateTime fechaIngreso;

    @NotBlank(message = "El NIT del proveedor es obligatorio")
    private String proveedorNit;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getTipoSemilla() {
        return tipoSemilla;
    }

    public void setTipoSemilla(String tipoSemilla) {
        this.tipoSemilla = tipoSemilla;
    }

    public double getPorcentajeGerminacion() {
        return porcentajeGerminacion;
    }

    public void setPorcentajeGerminacion(double porcentajeGerminacion) {
        this.porcentajeGerminacion = porcentajeGerminacion;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getProveedorNit() {
        return proveedorNit;
    }

    public void setProveedorNit(String proveedorNit) {
        this.proveedorNit = proveedorNit;
    }
}