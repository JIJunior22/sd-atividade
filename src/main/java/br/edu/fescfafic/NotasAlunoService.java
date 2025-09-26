package br.edu.fescfafic;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class NotasAlunoService extends UnicastRemoteObject implements INotasAluno {
    public NotasAlunoService() throws RemoteException {
        super();

    }

    @Override
    public Double media(double nota1, double nota2) throws RemoteException {
        System.out.printf("Calculando média de %.2f e %.2f%n", nota1, nota2);
        return (nota1 + nota2) / 2;
    }
}
