
package com.trabalho.filmes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "filmes")
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String diretor;
    private int anoLancamento;
    private String genero;
    private String classificacao;
    private int duracao;

    public Filme() {}

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String t) { this.titulo = t; }
    public String getDiretor() { return diretor; }
    public void setDiretor(String d) { this.diretor = d; }
    public int getAnoLancamento() { return anoLancamento; }
    public void setAnoLancamento(int a) { this.anoLancamento = a; }
    public String getGenero() { return genero; }
    public void setGenero(String g) { this.genero = g; }
    public String getClassificacao() { return classificacao; }
    public void setClassificacao(String c) { this.classificacao = c; }
    public int getDuracao() { return duracao; }
    public void setDuracao(int d) { this.duracao = d; }
}
