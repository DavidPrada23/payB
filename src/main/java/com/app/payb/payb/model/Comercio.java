package com.app.payb.payb.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Comercio {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String correo;
    private String tokenApi;

    @OneToMany(mappedBy = "comercio")
    private List<Pago> pagos;

}
