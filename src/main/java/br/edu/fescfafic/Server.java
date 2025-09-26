package br.edu.fescfafic;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            INotasAluno service = new NotasAlunoService();
            Naming.rebind("NotasAlunoService", service);

            System.out.println("Servidor RMI rodando na porta 1099...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
