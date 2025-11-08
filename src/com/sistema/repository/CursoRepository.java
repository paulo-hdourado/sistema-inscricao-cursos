package com.sistema.repository;

import java.util.List;

import com.sistema.model.Curso;

/**
 * Define o contrato para operações de persistência de dados
 * relacionadas aos Cursos.
 * As implementações desta interface são responsáveis por salvar,
 * buscar, atualizar e remover os dados do curso da fonte de dados.
 */
public interface CursoRepository {

	/**
	 * Persiste um novo objeto de curso na fonte de dados.
	 * @param curso O objeto Curso a ser salvo.
	 */
	public void adicionarCurso(Curso curso);

	/**
	 * Busca um curso específico pelo seu código.
	 * @param codigoDoCurso O código do curso a ser procurado.
	 * @return O objeto Curso encontrado, ou null se não existir.
	 */
	public Curso listarPorCodigo(String codigoDoCurso);

	/**
	 * Retorna uma lista com todos os cursos cadastrados.
	 * @return Uma List<Curso> com todos os cursos.
	 */
	public List<Curso> listarTodosOsCursos();

	/**
	 * Atualiza os dados de um curso existente na fonte de dados.
	 * A busca pelo curso a ser atualizado deve ser feita pelo seu código.
	 * @param curso O objeto Curso com os dados atualizados.
	 */
	public void atualizar(Curso curso);
	
	/**
	 * Busca um curso específico pelo seu código.
	 * @param codigoCurso O código do curso a ser procurado.
	 * @return O objeto Curso encontrado, ou null se não existir.
	 */
	public Curso buscarPorCodigo(String codigoCurso);

}
