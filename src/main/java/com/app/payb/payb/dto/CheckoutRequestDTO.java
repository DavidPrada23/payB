package com.app.payb.payb.dto;

import java.util.List;

import lombok.Data;

@Data
public class CheckoutRequestDTO {
    private Long comercioId;
    private List<ProductoDTO> productos;

    // Getters y Setters
}
