package com.sistema.repository;

import java.util.ArrayList;
import java.util.List;

import com.sistema.model.Curso;

/**
 * Implementação em memória da interface CursoRepository.
 * Esta classe utiliza um ArrayList para armazenar e gerenciar
 * os objetos de Curso durante a execução do programa.
 */
public class CursoRepositoryImpl implements CursoRepository {
	
	// Lista interna que armazena todos os cursos cadastrados.
	private final List<Curso> cursos = new ArrayList<>();

	/**
	 * Salva um novo objeto de curso na lista.
	 * @param curso O objeto Curso a ser adicionado.
	 */
	@Override
	public void adicionarCurso(Curso curso) {
		this.cursos.add(curso);
	}

	/**
	 * Busca um curso pelo seu código, ignorando maiúsculas/minúsculas.
	 * @param codigoDoCurso O código do curso a ser procurado.
	 * @return O objeto Curso encontrado, ou null se não existir.
	 */
	@Override
	public Curso listarPorCodigo(String codigoDoCurso) {

		for (Curso curso : this.cursos) {
			if (curso.getCodigo().equalsIgnoreCase(codigoDoCurso)) {
				return curso;
			}

		}
		return null;
	}

	/**
	 * Retorna uma cópia da lista de todos os cursos cadastrados.
	 * Criar uma nova ArrayList (cópia) protege a lista interna do repositório.
	 * @return Uma nova List<Curso> com todos os cursos.
	 */
	@Override
	public List<Curso> listarTodosOsCursos() {
		return new ArrayList<>(this.cursos);
	}

	/**
	 * Atualiza um curso na lista.
	 * Encontra o curso antigo pelo código e o substitui pelo novo objeto.
	 * @param cursoAtualizado O objeto Curso com os dados atualizados.
	 */
	@Override
	public void atualizar(Curso cursoAtualizado) {
		for (int i = 0; i < this.cursos.size(); i++) {
			if (this.cursos.get(i).getCodigo().equalsIgnoreCase(cursoAtualizado.getCodigo())) {
				this.cursos.set(i, cursoAtualizado);
				return;
			}
		}
	}

	/**
	 * Busca um curso pelo seu código, ignorando maiúsculas/minúsculas.
	 * (Nota: Este método é duplicado de 'listarPorCodigo')
	 * @param codigoCurso O código do curso a ser procurado.
	 * @return O objeto Curso encontrado, ou null se não existir.
	 */
	@Override
	public Curso buscarPorCodigo(String codigoCurso) {
		for (Curso curso : this.cursos) {
			if (curso.getCodigo().equalsIgnoreCase(codigoCurso)) {
				return curso;
			}
		}
		return null;
	}

}
