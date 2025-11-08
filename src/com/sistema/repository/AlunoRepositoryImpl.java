package com.sistema.repository;

import java.util.ArrayList;
import java.util.List;

import com.sistema.model.Aluno;

/**
 * Implementação em memória da interface AlunoRepository.
 * Esta classe utiliza um ArrayList para armazenar e gerenciar
 * os objetos de Aluno durante a execução do programa.
 */
public class AlunoRepositoryImpl implements AlunoRepository {
	
	// Lista interna que armazena todos os alunos cadastrados.
	private final List<Aluno> alunos = new ArrayList<>();

	/**
	 * Salva um novo objeto de aluno na lista.
	 * @param aluno O objeto Aluno a ser adicionado.
	 */
	@Override
	public void adicionarAluno(Aluno aluno) {
		this.alunos.add(aluno);
	}

	/**
	 * Retorna uma cópia da lista de todos os alunos cadastrados.
	 * Criar uma nova ArrayList (cópia) impede que a lista interna
	 * do repositório seja modificada por outras classes.
	 * @return Uma nova List<Aluno> com todos os alunos.
	 */
	@Override
	public List<Aluno> listarAlunos() {
		return new ArrayList<Aluno>(this.alunos);
	}

	/**
	 * Busca um aluno específico pelo seu número de matrícula.
	 * @param idMatricula O número da matrícula a ser procurado.
	 * @return O objeto Aluno encontrado, ou null se não existir.
	 */
	@Override
	public Aluno buscarPorMatricula(int idMatricula) {
		for (Aluno aluno : alunos) {
			if (aluno.getIdMatricula() == idMatricula) {
				return aluno;
			}
		}
		return null;
	}

}
