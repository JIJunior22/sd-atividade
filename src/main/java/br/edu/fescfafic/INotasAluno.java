package br.edu.fescfafic;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface INotasAluno extends Remote {

    void adicionarAluno(Aluno aluno) throws RemoteException;

    Aluno buscarAluno(int id) throws RemoteException;

    List<Aluno> listarAlunos() throws RemoteException;

    void atualizarAluno(Aluno aluno) throws RemoteException;

    void removerAluno(int id) throws RemoteException;

    Double media(double nota1, double nota2) throws RemoteException;
}
