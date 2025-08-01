package com.app.payb.payb.dto;

import com.app.payb.payb.model.PagoEstado;

import lombok.Data;

@Data
public class EstadoPagoResponseDTO {
    private String llave;
    private PagoEstado estado;
    private String referenciaBanco;

    // Getters y Setters
}
