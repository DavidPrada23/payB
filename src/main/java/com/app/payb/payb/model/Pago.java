package com.app.payb.payb.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Pago {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String llave;
    private int montoTotal;
    private LocalDateTime vencimiento;
    
    private String referenciaBanco;

    @Enumerated(EnumType.STRING)
    private PagoEstado estado; // Enum agregado

    @ManyToOne
    private Comercio comercio;

    @OneToMany(mappedBy = "pago", cascade = CascadeType.ALL)
    private List<DetallePago> detalles;

    // Getters y Setters
}
