package br.edu.fescfafic;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class NotasAlunoService extends UnicastRemoteObject implements INotasAluno {
    private final List<Aluno> alunos;

    public NotasAlunoService() throws RemoteException {
        super();
        this.alunos = new ArrayList<>();
    }

    @Override
    public void adicionarAluno(Aluno aluno) throws RemoteException {
        alunos.add(aluno);
        System.out.println("Aluno adicionado: " + aluno);
    }

    @Override
    public Aluno buscarAluno(int id) throws RemoteException {
        return alunos.stream()
                .filter(a -> a.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Aluno> listarAlunos() throws RemoteException {
        return new ArrayList<>(alunos);
    }

    @Override
    public void atualizarAluno(Aluno aluno) throws RemoteException {
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getId() == aluno.getId()) {
                alunos.set(i, aluno);
                System.out.println("Aluno atualizado: " + aluno);
                return;
            }
        }
    }

    @Override
    public void removerAluno(int id) throws RemoteException {
        alunos.removeIf(a -> a.getId() == id);
        System.out.println("Aluno removido com id: " + id);
    }

    @Override
    public Double media(double nota1, double nota2) throws RemoteException {
        return (nota1 + nota2) / 2.0;
    }
}
