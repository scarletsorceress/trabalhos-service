package com.tra.projeto.trabalhos_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tra.projeto.trabalhos_service.model.Trabalho;

public interface TrabalhoRepository extends JpaRepository<Trabalho, String> {
}
