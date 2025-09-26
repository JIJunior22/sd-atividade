package br.edu.fescfafic;

import java.rmi.Naming;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try {
            INotasAluno service = (INotasAluno) Naming.lookup("NotasAlunoService");
            System.out.println("Conectado ao servidor RMI!");

            Scanner sc = new Scanner(System.in);
            int opcao;

            do {
                System.out.println("\n=== Sistema de Notas ===");
                System.out.println("1. Adicionar aluno");
                System.out.println("2. Buscar aluno");
                System.out.println("3. Listar alunos");
                System.out.println("4. Atualizar aluno");
                System.out.println("5. Remover aluno");
                System.out.println("6. Calcular média rápida");
                System.out.println("0. Sair");
                System.out.print("Opção: ");
                opcao = sc.nextInt();

                switch (opcao) {
                    case 1 -> {
                        System.out.print("Mat.: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Nota 1: ");
                        double n1 = sc.nextDouble();
                        System.out.print("Nota 2: ");
                        double n2 = sc.nextDouble();
                        service.adicionarAluno(new Aluno(id, nome, n1, n2));
                    }
                    case 2 -> {
                        System.out.print("Mat. do aluno: ");
                        int id = sc.nextInt();
                        System.out.println(service.buscarAluno(id));
                    }
                    case 3 -> {
                        System.out.println("Lista de alunos:");
                        service.listarAlunos().forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.print("Mat. do aluno: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Novo nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Nova nota 1: ");
                        double n1 = sc.nextDouble();
                        System.out.print("Nova nota 2: ");
                        double n2 = sc.nextDouble();
                        service.atualizarAluno(new Aluno(id, nome, n1, n2));
                    }
                    case 5 -> {
                        System.out.print("Mat. do aluno: ");
                        int id = sc.nextInt();
                        service.removerAluno(id);
                    }
                    case 6 -> {
                        System.out.print("Nota 1: ");
                        double n1 = sc.nextDouble();
                        System.out.print("Nota 2: ");
                        double n2 = sc.nextDouble();
                        System.out.println("Média = " + service.media(n1, n2));
                    }
                }
            } while (opcao != 0);

            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
