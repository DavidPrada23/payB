package com.app.payb.payb.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.payb.payb.model.Comercio;

public interface ComercioRepository extends JpaRepository<Comercio, Long> {
    Optional<Comercio> findByTokenApi(String tokenApi);
}
