package com.sistema.model;

import java.time.LocalDate;

public class Inscricao {
	private final Aluno aluno;
	private final Curso curso;
	private final LocalDate dataInscricao;

	public Inscricao(Aluno aluno, Curso curso) {
		this.aluno = aluno;
		this.curso = curso;
		this.dataInscricao = LocalDate.now();
	}

	public LocalDate getDataInscricao() {
		return dataInscricao;
	}

	public Aluno getAluno() {
		return aluno;
	}

	public Curso getCurso() {
		return curso;
	}

}
