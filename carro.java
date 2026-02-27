package com.sgp.modelos;  // Pacote do projeto

public class Carro {
    
    private String marca;  // Marca do carro
    
    private int ano;  // Ano do carro

    // Construtor com parâmetros
    public Carro(String marca, int ano) {
        this.marca = marca;  
        this.ano = ano;
    }

    // Construtor padrão
    public Carro() {
        this.marca = "Toyota";
        this.ano = 2020;
    }

    // Método de informação do carro
    public void informacao() {
        System.out.println("Carro da marca " + marca + " do ano de " + ano + ".");
    }

    // Getter da marca
    public String getMarca() {
        return marca;
    }

    // Getter do ano
    public int getAno() {
        return ano;
    }

    // Setter da marca
    public void setMarca(String marca) {
        this.marca = marca;
    }

    // Setter do ano
    public void setAno(int ano) {
        this.ano = ano;
    }

    // Representação textual do carro
    @Override
    public String toString() {
        return "Carro [marca=" + marca + ", ano=" + ano + "]";
    }
}
