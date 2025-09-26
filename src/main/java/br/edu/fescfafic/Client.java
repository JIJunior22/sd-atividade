package br.edu.fescfafic;

import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            INotasAluno mediaAluno = (INotasAluno) Naming.lookup("rmi://localhost:1099/NotasAlunoService");
            System.out.println("Conectado ao servidor RMI!");

            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== Sistema de Notas ===");
                System.out.println("1. Calcular media");
                System.out.println("0. Encerrar");
                System.out.print("Escolha uma opção: ");

                int opcao = scanner.nextInt();

                if (opcao == 0) {
                    break;
                }

                System.out.print("Primeira Nota");
                int nota1 = scanner.nextInt();
                System.out.print("Segunda Nota");
                int nota2 = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        double media = mediaAluno.media(nota1, nota2);
                        System.out.println("A média deste aluno é: " + media);
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            }

            scanner.close();
            System.out.println("Cliente finalizado!");

        } catch (Exception e) {
            System.err.println("Erro no cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

