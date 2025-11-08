package com.sistema.repository;

import java.util.List;

import com.sistema.model.Aluno;

/**
 * Define o contrato para operações de persistência de dados
 * relacionadas aos Alunos.
 * As implementações desta interface são responsáveis por salvar,
 * buscar e listar os dados dos alunos da fonte de dados (ex: lista ou banco de dados).
 */
public interface AlunoRepository {

	/**
	 * Persiste um novo objeto de aluno na fonte de dados.
	 * @param aluno O objeto Aluno a ser salvo.
	 */
	public void adicionarAluno(Aluno aluno);
	
	/**
	 * Retorna uma lista com todos os alunos cadastrados.
	 * @return Uma List<Aluno> com todos os alunos.
	 */
	public List<Aluno> listarAlunos();
	
	/**
	 * Busca um aluno específico pelo seu número de matrícula.
	 * @param idMatricula O número da matrícula a ser procurado.
	 * @return O objeto Aluno encontrado, ou null se não existir.
	 */
	public Aluno buscarPorMatricula(int idMatricula);
}
