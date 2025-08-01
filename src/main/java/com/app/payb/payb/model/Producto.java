package com.app.payb.payb.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Producto {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int precioUnitario;

    // (Opcional) relación con DetallePago si es necesario
}
