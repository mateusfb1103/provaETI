package com.example.provaETI.repository;

import com.example.provaETI.model.Periferico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerifericoRepository extends JpaRepository<Periferico, Long> {
}