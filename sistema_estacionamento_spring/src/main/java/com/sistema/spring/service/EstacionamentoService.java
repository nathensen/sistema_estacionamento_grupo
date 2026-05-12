package com.sistema.spring.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.sistema.spring.model.Ticket;
import com.sistema.spring.model.Vaga;
import com.sistema.spring.model.Veiculo;

public class EstacionamentoService {

    private List<Vaga> vagas = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    private int contadorTicket = 1;

    public void cadastrarVaga(int numero) {
        vagas.add(new Vaga(numero));
        System.out.println("Vaga cadastrada com sucesso!");
    }

    public void listarVagasDisponiveis() {
        System.out.println("\n=== VAGAS DISPONÍVEIS ===");

        for (Vaga vaga : vagas) {
            if (!vaga.isOcupada()) {
                System.out.println(vaga);
            }
        }
    }

    public void registrarEntrada(String placa, String modelo, String cor) {

        Vaga vagaLivre = null;

        for (Vaga vaga : vagas) {
            if (!vaga.isOcupada()) {
                vagaLivre = vaga;
                break;
            }
        }

        if (vagaLivre == null) {
            System.out.println("Não há vagas disponíveis.");
            return;
        }

        Veiculo veiculo = new Veiculo(placa, modelo, cor);

        vagaLivre.setOcupada(true);

        Ticket ticket = new Ticket(
                contadorTicket++,
                veiculo,
                vagaLivre,
                LocalDateTime.now()
        );

        tickets.add(ticket);

        System.out.println("Entrada registrada!");
        System.out.println("Vaga: " + vagaLivre.getNumero());
        System.out.println("Hora entrada: " + ticket.getHoraEntrada());
    }

    public void registrarSaida(String placa) {

        for (Ticket ticket : tickets) {

            if (ticket.getVeiculo().getPlaca().equalsIgnoreCase(placa)
                    && ticket.getHoraSaida() == null) {

                ticket.setHoraSaida(LocalDateTime.now());

                long horas = Duration.between(
                        ticket.getHoraEntrada(),
                        ticket.getHoraSaida()
                ).toHours();

                if (horas < 1) {
                    horas = 1;
                }

                double valor = horas * 5;

                ticket.setValor(valor);

                ticket.getVaga().setOcupada(false);

                System.out.println("\n=== SAÍDA REGISTRADA ===");
                System.out.println("Tempo utilizado: " + horas + " hora(s)");
                System.out.println("Valor total: R$" + valor);

                return;
            }
        }

        System.out.println("Veículo não encontrado.");
    }

    public void consultarTicket(int id) {

        for (Ticket ticket : tickets) {
            if (ticket.getId() == id) {
                System.out.println(ticket);
                return;
            }
        }

        System.out.println("Ticket não encontrado.");
    }

    public void listarVeiculosEstacionados() {

        System.out.println("\n=== VEÍCULOS ESTACIONADOS ===");

        for (Ticket ticket : tickets) {

            if (ticket.getHoraSaida() == null) {
                System.out.println(ticket.getVeiculo());
            }
        }
    }
}
