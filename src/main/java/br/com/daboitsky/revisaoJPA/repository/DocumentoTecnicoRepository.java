package br.com.daboitsky.revisaoJPA.repository;

import br.com.daboitsky.revisaoJPA.entity.DocumentoTecnico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoTecnicoRepository extends JpaRepository<DocumentoTecnico, Long> {
}
