package com.fatec.cadastro.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.cadastro.modelo.Carro;
import com.fatec.cadastro.repositorio.CarroCrud;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class CarroControle {
    @Autowired
    private CarroCrud repositorio;

    @GetMapping("/carros")
    public List<Carro> carros() {
        return repositorio.findAll();
    }
    
}
