package model;

import java.time.Year;

public class Livro {
    private Integer codigo;
    private String titulo;
    private String autor;
    private Integer ano;
    private boolean disponivel = true;

    public Livro(Integer codigo, String titulo, String autor, Integer ano) {
        if(codigo == null || codigo <= 0){
            throw new IllegalArgumentException("Código inválido!");
        }
        if(titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título inválido!");
        }
        if(autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor inválido!");
        }
        if(ano == null || ano < 1450 || ano > Year.now().getValue()) {
            throw new IllegalArgumentException("Ano inválido!");
        }

        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
    }

    public Integer getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int  getAno() {
        return ano;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }

    public void exibirDados() {
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + ano);
    }

    @Override
    public String toString() {
        String situacao = Boolean.TRUE.equals(disponivel) ? "Disponivel" : "Emprestado";
        return  String.format(
             "Codigo: %d | Título: %s | Autor: %s |   Ano: %d | Situação: %s",
             codigo, titulo, autor, ano, situacao
        );
    }
}
