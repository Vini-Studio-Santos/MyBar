package com.Trabalho.MyBar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.Trabalho.MyBar.model.Conta;

public interface ContaRepository extends JpaRepository<Conta, Integer>{

	
}
