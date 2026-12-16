package com.danielkolocka.insidersignal.repository;

import com.danielkolocka.insidersignal.entity.Holding;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface HoldingRepository extends JpaRepository<Holding, Long> {
    Optional<Holding> findByTicker(String ticker);
    Boolean existsByTicker(String ticker);
}
