package com.Erikboo.demo.controller;

import com.Erikboo.demo.infrastructure.entity.Cliente;
import com.Erikboo.demo.services.ClienteServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Cliente")
@RequiredArgsConstructor
public class ClienteController {
    private final ClienteServices clienteServices;

    @PostMapping
    public ResponseEntity<Cliente> salvarclientes(@RequestBody Cliente cliente) {
        return ResponseEntity.accepted().body(clienteServices.salvarcliente(cliente));
    }

    @DeleteMapping
    public ResponseEntity<Cliente> deletarcliente(@RequestParam String cpf){
        return ResponseEntity.ok().body(clienteServices.deletarcliente(cpf));
    }

    @GetMapping("/cpf")
    public ResponseEntity<Cliente> buscarclientesCPF(@RequestParam String cpf){
        return ResponseEntity.ok().body(clienteServices.buscarclienteCPF(cpf));
    }
    @GetMapping("/name")
    public ResponseEntity<Cliente> buscarclienteNAME(@RequestParam String name){
        return ResponseEntity.ok().body(clienteServices.buscarclienteName(name));
    }
    @PutMapping
    public ResponseEntity<Cliente> alterarcliente(@RequestBody Cliente cliente){
        return ResponseEntity.ok().body(clienteServices.alterarcliente(cliente));
    }
    @GetMapping("/teste")
    public String teste() {
        return "Aplicação correta";
    }
}

