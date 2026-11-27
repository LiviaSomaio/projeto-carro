package br.edu.unisal.cadastrospring.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.unisal.cadastrospring.domain.Carro;

public interface CarroRepository extends JpaRepository<Carro, Long> {

}
