package com.sistema.service;

import java.util.ArrayList;
import java.util.List;

import com.sistema.model.Aluno;
import com.sistema.model.Curso;
import com.sistema.model.Inscricao;
import com.sistema.repository.AlunoRepository;
import com.sistema.repository.CursoRepository;
import com.sistema.repository.InscricaoRepository;

public class InscricaoServiceImpl implements InscricaoService {

	private final AlunoRepository alunoRepositoryImpl;
	private final CursoRepository cursoRepositoryImpl;
	private final InscricaoRepository inscricaoRepositoryImpl;

	private int proximoAluno = 1;

	public InscricaoServiceImpl(AlunoRepository alunoRepositoryImpl, CursoRepository cursoRepositoryImpl,
			InscricaoRepository inscricaoRepositoryImpl) {
		this.alunoRepositoryImpl = alunoRepositoryImpl;
		this.cursoRepositoryImpl = cursoRepositoryImpl;
		this.inscricaoRepositoryImpl = inscricaoRepositoryImpl;
	}

	@Override
	public Aluno cadastrarAluno(String nome, String email) {

		int novoId = this.proximoAluno++;
		Aluno aluno = new Aluno(novoId, nome, email);
		this.alunoRepositoryImpl.adicionarAluno(aluno);
		return aluno;
//		System.out.println("Aluno: '" + aluno.getNome() +"' | ID: '" + aluno.getIdMatricula() + "' cadastrado com sucesso");
	}

	@Override
	public List<Aluno> listarAlunos() {
		return this.alunoRepositoryImpl.listarAlunos();
	}

	@Override
	public Curso cadastrarCurso(String codigo, String nome, String instrutor, int vagasTotais) {

		//Impede o cadastro de cursos com o mesmo código
		if (this.cursoRepositoryImpl.listarPorCodigo(codigo) != null) {
			System.out.println("Erro! Já existe um curso '" + codigo + "' cadastrado.");
			return null;
		}

		Curso novoCurso = new Curso(codigo, nome, instrutor, vagasTotais);
		this.cursoRepositoryImpl.adicionarCurso(novoCurso);
		return novoCurso;
	}
	

	@Override
	public List<Curso> listarCursos() {
		return this.cursoRepositoryImpl.listarTodosOsCursos();
	}

	@Override
	public Inscricao realizarInscricao(int idMatricula, String codigoCurso) {

		//Busca as entidades principais no banco de dados (simulado)
		Aluno aluno = this.alunoRepositoryImpl.buscarPorMatricula(idMatricula);
		Curso curso = this.cursoRepositoryImpl.buscarPorCodigo(codigoCurso);

		//Validação de inscrição duplicada
		if (this.inscricaoRepositoryImpl.buscarPorAluno(aluno, curso) != null) {
			System.out
					.println("Já existe uma cadastro do aluno '" + aluno.getIdMatricula() + "' para o curso informado");
			return null;
		}

		//Validação de vagas
		if (curso.getVagasDisponiveis() == 0) {
			System.out.println("Vagas esgotadas para o curso " + curso.getNome());
			return null;
		}

		//Atualiza o estado do curso e cria a inscrição
		curso.setVagasDisponiveis(curso.getVagasDisponiveis() - 1);
		this.cursoRepositoryImpl.atualizar(curso); //Persiste a mudança no número de vagas
		
		Inscricao novaInscricao = new Inscricao(aluno, curso);
		this.inscricaoRepositoryImpl.realizarInscricao(novaInscricao);
		return novaInscricao;
	}

	@Override
	public boolean cancelarInscricao(int IdMatricula, String codigoCurso) {

		//Busca as entidades principais
		Aluno aluno = this.alunoRepositoryImpl.buscarPorMatricula(IdMatricula);
		Curso curso = this.cursoRepositoryImpl.buscarPorCodigo(codigoCurso);

		//Validações de existência
		if (aluno == null) {
			System.out.println("Aluno não encontrado.");
			return false;
		}

		if (curso == null) {
			System.out.println("Curso não encontrado.");
			return false;
		}

		Inscricao inscricaoARemover = this.inscricaoRepositoryImpl.buscarPorAluno(aluno, curso);

		if (inscricaoARemover != null) {
			// Remove a inscrição e devolve a vaga para o curso
			this.inscricaoRepositoryImpl.remover(inscricaoARemover);
			curso.setVagasDisponiveis(curso.getVagasDisponiveis() + 1); //Devolve a vaga
			this.cursoRepositoryImpl.atualizar(curso); //Persiste a mudança
			return true;

		} else {
			System.out.println("Inscrição não encontrada.");
			return false;
		}
	}

	@Override
	public List<Inscricao> listarInscricoesDoAluno(int idMatricula) {

		Aluno aluno = this.alunoRepositoryImpl.buscarPorMatricula(idMatricula);

		if (aluno == null) {
			System.out.println("Nenhum aluno encontrado com a matricula '" + idMatricula + "'.");
			return new ArrayList<>();
		}

		return this.inscricaoRepositoryImpl.listarInscricoesPorId(idMatricula);
	}

}
