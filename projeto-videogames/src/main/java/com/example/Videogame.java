package com.example;

public class Videogame {
    private int id;
    private String nome;
    private String plataforma;
    private double preco;

    // Construtor completo para inserção manual - banco gera o ID
    public Videogame(String nome, String plataforma, double preco) {
        this.nome = nome;
        this.plataforma = plataforma;
        this.preco = preco;
    }

    //Linha apenas com ID
    public Videogame(int id) {
        this.id = id;
        this.nome = "Desconhecido";
        this.plataforma = "Desconhecida";
        this.preco = 0.0;
    }

    //Linha com ID e Nome
    public Videogame(int id, String nome) {
        this(id);
        this.nome = nome;
    }

    //Linha com ID, Nome e Plataforma 
    public Videogame(int id, String nome, String plataforma) {
        this(id, nome);
        this.plataforma = plataforma;
    }

    //Linha completa com todos os atributos
    public Videogame(int id, String nome, String plataforma, double preco) {
        this.id = id;
        this.nome = nome;
        this.plataforma = plataforma;
        this.preco = preco;
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getPlataforma() { return plataforma; }
    public double getPreco() { return preco; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }
    public void setPreco(double preco) { this.preco = preco; }
}