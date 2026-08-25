package br.com.example.appCarro2.services;

import br.com.example.appCarro2.dtos.CarrosRequestDto;
import br.com.example.appCarro2.entidades.Carro;
import br.com.example.appCarro2.repositorio.CarrosRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarrosService {

    @Autowired
    private CarrosRepositorio carrosRepositorio;

    public List<Carro> listar(){ return carrosRepositorio.findAll();}

    public Carro criar(CarrosRequestDto carros){
        Carro carroSaida = new Carro();
        carroSaida.setMarca(carros.getMarca());
        carroSaida.setModelo(carros.getModelo());


        return carrosRepositorio.save(carroSaida);
    }

    public boolean deletar(Long id) {
        if (!carrosRepositorio.existsById(id)) {
            return false;
        }
        carrosRepositorio.deleteById(id);
        return true;
    }

    public Carro atualizar(Long id, CarrosRequestDto carros) {
        Carro carroExistente = carrosRepositorio.findById(id).orElse(null);

        if (carroExistente == null) {
            return null;
        }

        carroExistente.setMarca(carros.getMarca());
        carroExistente.setModelo(carros.getModelo());

        return carrosRepositorio.save(carroExistente);
    }
}
