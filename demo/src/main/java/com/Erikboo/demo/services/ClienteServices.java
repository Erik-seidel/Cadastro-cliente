package com.Erikboo.demo.services;

import com.Erikboo.demo.infrastructure.entity.Cliente;
import com.Erikboo.demo.infrastructure.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ClienteServices {

    private final ClienteRepository clienteRepository;

    public Cliente salvarcliente(Cliente cliente){
        Cliente cadastrados = clienteRepository.findByCpf(cliente.getCpf());

        if (Objects.nonNull(cadastrados)){
            throw new RuntimeException("cliente já cadastrado.");
        }else {
            return clienteRepository.save(cliente);
        }
    }

    public Cliente buscarclienteCPF(String cpf){
        Cliente cliente = clienteRepository.findByCpf(cpf);
        return cliente;
    }
    public Cliente buscarclienteName(String name){
        Cliente cliente = clienteRepository.findByName(name);
        return cliente;
    }
    public Cliente buscarclienteID(String id){
        Cliente cliente = clienteRepository.findByCpf(id);
        return cliente;
    }

    public Cliente deletarcliente(String cpf){
        clienteRepository.deleteByCpf(cpf);
        return null;
    }
    public Cliente alterarcliente(Cliente cliente){
        Cliente clienteBanco = clienteRepository.findByCpf(cliente.getCpf());
        clienteBanco.setName(cliente.getName());
        clienteBanco.setFone(cliente.getFone());
        clienteBanco.setObs(cliente.getObs());

            return clienteRepository.save(clienteBanco);
        }
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
}
