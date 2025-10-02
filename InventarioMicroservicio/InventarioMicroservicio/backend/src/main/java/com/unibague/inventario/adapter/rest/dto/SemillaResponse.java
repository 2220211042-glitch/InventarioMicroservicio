package com.unibague.inventario.adapter.rest.dto;

import java.time.LocalDateTime;

/**
 * DTO de respuesta que representa una semilla. Se utiliza para exponer
 * únicamente los datos necesarios al cliente REST. 
 */
public class SemillaResponse {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String tipoSemilla;
    private double porcentajeGerminacion;
    private LocalDateTime fechaIngreso;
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