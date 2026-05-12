package com.sistema.spring.model;

import java.time.LocalDateTime;

public class Ticket {

    private int id;
    private Veiculo veiculo;
    private Vaga vaga;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSaida;
    private double valor;

    public Ticket(int id, Veiculo veiculo, Vaga vaga, LocalDateTime horaEntrada) {
        this.id = id;
        this.veiculo = veiculo;
        this.vaga = vaga;
        this.horaEntrada = horaEntrada;
    }

    public int getId() {
        return id;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Vaga getVaga() {
        return vaga;
    }

    public LocalDateTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalDateTime getHoraSaida() {
        return horaSaida;
    }

    public void setHoraSaida(LocalDateTime horaSaida) {
        this.horaSaida = horaSaida;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Ticket #" + id +
                "\nVeículo: " + veiculo +
                "\nVaga: " + vaga.getNumero() +
                "\nEntrada: " + horaEntrada +
                "\nSaída: " + horaSaida +
                "\nValor: R$" + valor;
    }
}
