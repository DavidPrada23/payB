package com.app.payb.payb.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.payb.payb.model.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {
    Optional<Pago> findByLlave(String llave);
}
