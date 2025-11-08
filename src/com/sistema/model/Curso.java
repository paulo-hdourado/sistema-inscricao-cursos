package com.sistema.model;

public class Curso {
	private final String codigo;
	private final String nome;
	private final String instrutor;
	private final int vagasTotais;
	private int vagasDisponiveis;

	public Curso(String codigo, String nome, String instrutor, int vagasTotais) {
		this.codigo = codigo;
		this.nome = nome;
		this.instrutor = instrutor;
		this.vagasTotais = vagasTotais;
		this.vagasDisponiveis = vagasTotais;
	}

	public int getVagasDisponiveis() {
		return vagasDisponiveis;
	}

	public void setVagasDisponiveis(int vagasDisponiveis) {
		this.vagasDisponiveis = vagasDisponiveis;
	}

	public String getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}

	public String getInstrutor() {
		return instrutor;
	}

	public int getVagasTotais() {
		return vagasTotais;
	}


}
