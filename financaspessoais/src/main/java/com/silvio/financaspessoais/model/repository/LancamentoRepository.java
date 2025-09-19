package com.silvio.financaspessoais.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.silvio.financaspessoais.model.entity.Lancamento;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

}
