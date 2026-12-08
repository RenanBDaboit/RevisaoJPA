package br.com.daboitsky.revisaoJPA.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_serie", length = 50, nullable = false, unique = true)
    private String numeroSerie;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(name = "linha_producao", length = 100, nullable = false)
    private String linhaProducao;

    @Column(name = "data_fabricacao", nullable = false)
    private LocalDate dataFabricacao;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Certificado> certificados;

    @OneToMany(mappedBy = "produto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DocumentoTecnico> documentosTecnicos;
}
