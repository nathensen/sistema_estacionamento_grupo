package com.sistema.spring;

import java.util.Scanner;

import com.sistema.spring.service.EstacionamentoService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EstacionamentoService estacionamento = new EstacionamentoService();

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE ESTACIONAMENTO =====");
            System.out.println("1 - Registrar entrada");
            System.out.println("2 - Registrar saída");
            System.out.println("3 - Listar vagas disponíveis");
            System.out.println("4 - Consultar ticket");
            System.out.println("5 - Cadastrar vaga");
            System.out.println("6 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Placa: ");
                    String placa = sc.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Cor: ");
                    String cor = sc.nextLine();

                    estacionamento.registrarEntrada(placa, modelo, cor);

                    break;

                case 2:

                    System.out.print("Digite a placa: ");
                    String placaSaida = sc.nextLine();

                    estacionamento.registrarSaida(placaSaida);

                    break;

                case 3:

                    estacionamento.listarVagasDisponiveis();

                    break;

                case 4:

                    System.out.print("Digite o ID do ticket: ");
                    int id = sc.nextInt();

                    estacionamento.consultarTicket(id);

                    break;

                case 5:

                    System.out.print("Número da vaga: ");
                    int numero = sc.nextInt();

                    estacionamento.cadastrarVaga(numero);

                    break;

                case 6:

                    estacionamento.listarVeiculosEstacionados();

                    break;

                case 0:

                    System.out.println("Sistema encerrado.");

                    break;

                default:

                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}
