package br.com.daboitsky.revisaoJPA.repository;

import br.com.daboitsky.revisaoJPA.entity.Certificado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CertificadoRepository extends JpaRepository<Certificado, Long> {
}
