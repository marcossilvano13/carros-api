package br.com.example.appCarro2.repositorio;

import br.com.example.appCarro2.entidades.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarrosRepositorio extends JpaRepository<Carro, Long> {
}
