package com.projetoAprendendoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoAprendendoValidation.entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository<Medicamento, Long> {

}
