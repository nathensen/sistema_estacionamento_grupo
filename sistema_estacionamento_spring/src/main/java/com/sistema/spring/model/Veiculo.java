package com.sistema.spring.model;

public class Veiculo {

    private String placa;
    private String modelo;
    private String cor;

    public Veiculo(String placa, String modelo, String cor) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    @Override
    public String toString() {
        return "Placa: " + placa +
                " | Modelo: " + modelo +
                " | Cor: " + cor;
    }
}
