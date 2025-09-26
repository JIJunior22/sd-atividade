package br.edu.fescfafic;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("Registro RMI criado na porta 1099");

            INotasAluno notasAluno = new NotasAlunoService();

            Naming.rebind("rmi://localhost:1099/NotasAlunoService", notasAluno);
            System.out.println("Serviço de Notas registrado!");
            System.out.println("Servidor RMI rodando...");

        } catch (Exception e) {
            System.err.println("Erro no servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
