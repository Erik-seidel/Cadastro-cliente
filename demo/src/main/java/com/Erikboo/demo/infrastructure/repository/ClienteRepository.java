package com.Erikboo.demo.infrastructure.repository;

import com.Erikboo.demo.infrastructure.entity.Cliente;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Cliente findByCpf(String cpf);
    Cliente findByName(String name);

    @Transactional
    void deleteByCpf(String cpf);

    Cliente findByNameAndCpf(String name, String cpf);
}

