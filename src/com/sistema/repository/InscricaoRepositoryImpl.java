package com.sistema.repository;

import java.util.ArrayList;
import java.util.List;

import com.sistema.model.Aluno;
import com.sistema.model.Curso;
import com.sistema.model.Inscricao;

/**
 * Implementação em memória da interface InscricaoRepository.
 * Esta classe utiliza um ArrayList para armazenar e gerenciar
 * os objetos de Inscricao durante a execução do programa.
 */
public class InscricaoRepositoryImpl implements InscricaoRepository {
	
	// Lista interna que armazena todas as inscrições ativas.
	private final List<Inscricao> inscricoes = new ArrayList<>();

	/**
	 * Salva um novo objeto de inscrição na lista.
	 * @param inscricao O objeto Inscricao a ser adicionado.
	 */
	@Override
	public void realizarInscricao(Inscricao inscricao) {
		this.inscricoes.add(inscricao);
	}

	/**
	 * Busca uma inscrição específica com base na combinação de um aluno e um curso.
	 * Compara pelos IDs únicos (matrícula e código do curso).
	 * @param aluno O objeto Aluno.
	 * @param curso O objeto Curso.
	 * @return A Inscricao encontrada, ou null se não existir.
	 */
	@Override
	public Inscricao buscarPorAluno(Aluno aluno, Curso curso) {

		for (Inscricao inscricao : this.inscricoes) {
			if (inscricao.getAluno().getIdMatricula() == aluno.getIdMatricula()
					&& inscricao.getCurso().getCodigo().equalsIgnoreCase(curso.getCodigo())) {
				return inscricao;
			}
		}

		return null;

		/*
		 * for (int i = 0; i < this.inscricoes.size(); i++) { if
		 * (this.inscricoes.get(i).getAluno().getIdMatricula() == aluno.getIdMatricula()
		 * && this.inscricoes.get(i).getCurso().getCodigo().equalsIgnoreCase(curso.
		 * getCodigo())) {
		 * 
		 * return null; } } return null;
		 */
	}

	/**
	 * Remove um objeto de inscrição da lista.
	 * @param inscricao O objeto Inscricao a ser removido.
	 */
	@Override
	public void remover(Inscricao inscricao) {
		this.inscricoes.remove(inscricao);
	}

	/**
	 * Lista todas as inscrições de um aluno específico.
	 * @param idAluno A matrícula do aluno a ser consultado.
	 * @return Uma nova List<Inscricao> contendo as inscrições do aluno.
	 */
	@Override
	public List<Inscricao> listarInscricoesPorId(int idAluno) {

		// Cria uma lista de resultado para não expor a lista interna.
		List<Inscricao> inscricoesDoAluno = new ArrayList<>();

		for (Inscricao inscricao : this.inscricoes) {
			if (inscricao.getAluno().getIdMatricula() == idAluno) {
				inscricoesDoAluno.add(inscricao);
			}
		}

		return inscricoesDoAluno;
	}

}
