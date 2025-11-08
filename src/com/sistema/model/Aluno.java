package com.sistema.model;

public class Aluno {
	private final int idMatricula;
	private final String nome;
	private final String email;

	public Aluno(int idMatricula, String nome, String email) {
		this.idMatricula = idMatricula;
		this.nome = nome;
		this.email = email;
	}

	public int getIdMatricula() {
		return idMatricula;
	}

	public String getNome() {
		return nome;
	}

	public String getEmail() {
		return email;
	}

}
