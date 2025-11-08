package com.sistema.repository;

import java.util.List;

import com.sistema.model.Aluno;
import com.sistema.model.Curso;
import com.sistema.model.Inscricao;

/**
 * Define o contrato para operações de persistência de dados
 * relacionadas às inscrições.
 * As implementações desta interface são responsáveis por salvar,
 * buscar e remover os dados de inscrição da fonte de dados (ex: lista ou banco de dados).
 */
public interface InscricaoRepository {

	/**
	 * Persiste um novo objeto de inscrição na fonte de dados.
	 * @param inscricao O objeto Inscricao a ser salvo.
	 */
	public void realizarInscricao(Inscricao inscricao);

	/**
	 * Busca por uma inscrição específica baseada no aluno e no curso.
	 * @param aluno O Aluno associado à inscrição.
	 * @param curso O Curso associado à inscrição.
	 * @return O objeto Inscricao encontrado, ou null se não existir.
	 */
	public Inscricao buscarPorAluno(Aluno aluno, Curso curso);

	/**
	 * Remove uma inscrição específica da fonte de dados.
	 * @param inscricao O objeto Inscricao a ser removido.
	 */
	public void remover(Inscricao inscricao);

	/**
	 * Retorna uma lista com todas as inscrições de um aluno específico.
	 * @param idAluno A matrícula do aluno a ser consultado.
	 * @return Uma List<Inscricao> com as inscrições do aluno.
	 */
	public List<Inscricao> listarInscricoesPorId(int idAluno);
}
