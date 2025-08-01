package com.app.payb.payb.dto;

import lombok.Data;

@Data
public class ConfirmacionPagoDTO {
    private String llave;
    private String referenciaBanco;
    private int montoTotal;

    // Getters y Setters
}
