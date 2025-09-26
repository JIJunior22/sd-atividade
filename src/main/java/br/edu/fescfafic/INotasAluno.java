package br.edu.fescfafic;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface INotasAluno extends Remote {
    Double media(double nota1, double nota2) throws RemoteException;
}
