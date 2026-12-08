package br.com.daboitsky.revisaoJPA.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "documento_tecnico")
public class DocumentoTecnico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @Column(length = 30, nullable = false)
    private String tipo;

    @Column(length = 150, nullable = false)
    private String titulo;

    @Column(name = "url_arquivo", nullable = false)
    private String urlArquivo;

    @Column(length = 20, nullable = false)
    private String versao;
}
