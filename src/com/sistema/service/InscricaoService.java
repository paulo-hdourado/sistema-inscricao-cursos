package com.sistema.service;

import java.util.List;

import com.sistema.model.Aluno;
import com.sistema.model.Curso;
import com.sistema.model.Inscricao;

/**
 * Define os contratos de serviço para a lógica de negócio do sistema de
 * inscrições. As implementações desta interface são responsáveis por validar
 * regras e coordenar as ações dos repositórios.
 */
public interface InscricaoService {

	/**
	 * Cadastra um novo aluno no sistema. Gera uma matrícula única para um novo
	 * aluno.
	 * 
	 * *@param nome  O nome completo do aluno.
	 * @param email O endereço de e-mail do aluno.
	 * @return O objeto Aluno que foi criado e salvo.
	 */
	public Aluno cadastrarAluno(String nome, String email);

	/**
	 * Lista todos os alunos cadastrados no sistema.
	 * * @return Uma List<Aluno> com todos os alunos.
	 */
	public List<Aluno> listarAlunos();

	/**
	 * Cadastra um novo curso.
	 * A implementação deve validar se o código do curso já existe.
	 * * @param codigo O código único do curso (ex: "JAVA-01").
	 * @param nome O nome do curso.
	 * @param instrutor O nome do instrutor.
	 * @param vagasTotais O número inicial de vagas.
	 * @return O Curso criado, ou null se o código já estiver em uso.
	 */
	public Curso cadastrarCurso(String codigo, String nome, String instrutor, int vagasTotais);

	/**
	 * Lista todos os cursos cadastrados no sistema.
	 * * @return Uma List<Curso> com todos os cursos.
	 */
	public List<Curso> listarCursos();

	/**
	 * Inscreve um aluno em um curso, aplicando as regras de negócio
	 * (ex: verificar vagas, checar duplicidade).
	 * * @param idMatricula A matrícula do aluno.
	 * @param codigoCurso O código do curso.
	 * @return A Inscricao criada, ou null se a inscrição for negada.
	 */
	public Inscricao realizarInscricao(int idMatricula, String codigoCurso);

	/**
	 * Cancela uma inscrição existente.
	 * A implementação deve devolver a vaga ao curso.
	 * * @param IdMatricula A matrícula do aluno.
	 * @param codigoCurso O código do curso.
	 * @return true se o cancelamento foi feito, false se a inscrição não foi encontrada.
	 */
	public boolean cancelarInscricao(int IdMatricula, String codigoCurso);

	/**
	 * Lista todas as inscrições de um aluno específico.
	 * * @param idMatricula A matrícula do aluno para consulta.
	 * @return Uma List<Inscricao> com as inscrições do aluno.
	 */
	public List<Inscricao> listarInscricoesDoAluno(int idMatricula);

}
