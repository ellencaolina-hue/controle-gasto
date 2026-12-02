package com.exemplo.gastos.repository;

import com.exemplo.gastos.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GastoRepository
        extends JpaRepository<Gasto, Long> {
}