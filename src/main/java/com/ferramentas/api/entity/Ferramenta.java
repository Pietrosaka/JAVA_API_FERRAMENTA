package com.ferramentas.api.entity;

import com.ferramentas.api.Enums.TipoFerramenta;
import jakarta.persistence.*;

@Entity
@Table(name = "TDS_TB_FERRAMENTA")
public class Ferramenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 255)
    private String descricao;

    @Enumerated(EnumType.STRING)
    private TipoFerramenta tipo;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public TipoFerramenta getTipo() { return tipo; }
    public void setTipo(TipoFerramenta tipo) { this.tipo = tipo; }
}
