package br.com.example.appCarro2.controller;

import br.com.example.appCarro2.dtos.CarrosRequestDto;
import br.com.example.appCarro2.entidades.Carro;
import br.com.example.appCarro2.services.CarrosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;



import java.util.List;

@Controller
@RequestMapping("/carros")
public class CarrosController {

    @Autowired
    private CarrosService carrosService;

    @GetMapping("/listar")
    public ResponseEntity<List<Carro>> listar(){
        return ResponseEntity.ok(carrosService.listar());
    }

    @PostMapping("/criar")
    public ResponseEntity<Carro> criar(@RequestBody CarrosRequestDto carros){
        return ResponseEntity.status(201).body(carrosService.criar(carros));
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Carro> atualizar(@PathVariable Long id, @RequestBody CarrosRequestDto carros){
        Carro carroAtualizado = carrosService.atualizar(id, carros);

        if (carroAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(carroAtualizado);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        boolean removido = carrosService.deletar(id);

        if (!removido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
