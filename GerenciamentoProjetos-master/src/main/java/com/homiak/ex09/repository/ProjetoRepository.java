package com.homiak.ex09.repository;

import com.homiak.ex09.models.ProjetoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjetoRepository extends JpaRepository<ProjetoModel, Long> {
    Optional<ProjetoModel> findByUsername(String user);
}