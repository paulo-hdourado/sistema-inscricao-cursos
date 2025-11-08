package com.sistema.app;

import java.util.List;
import java.util.Scanner;

import com.sistema.model.Aluno;
import com.sistema.model.Curso;
import com.sistema.model.Inscricao;
import com.sistema.repository.AlunoRepository;
import com.sistema.repository.AlunoRepositoryImpl;
import com.sistema.repository.CursoRepository;
import com.sistema.repository.CursoRepositoryImpl;
import com.sistema.repository.InscricaoRepository;
import com.sistema.repository.InscricaoRepositoryImpl;
import com.sistema.service.InscricaoService;
import com.sistema.service.InscricaoServiceImpl;

/**
 * Ponto de entrada principal da aplicação de console.
 * Esta classe é responsável pela interface com o usuário (UI),
 * inicialização dos serviços e orquestração das chamadas.
 */
public class Main {

	private static final Scanner scanner = new Scanner(System.in);
	
	// Declaração da camada de serviço, que contém a lógica de negócio.
	private static InscricaoService inscricaoService;

	
	public static void main(String[] args) {

		// --- INICIALIZAÇÃO DO SISTEMA (INJEÇÃO DE DEPENDÊNCIA MANUAL) ---
		// Instancia as implementações concretas da camada de dados (Repositórios).
		AlunoRepository alunoRepo = new AlunoRepositoryImpl();
		CursoRepository cursoRepo = new CursoRepositoryImpl();
		InscricaoRepository inscricaoRepo = new InscricaoRepositoryImpl();

		// Injeta as dependências (repositórios) no construtor da camada de serviço.
		// A partir daqui, a aplicação usará a interface 'inscricaoService'.
		inscricaoService = new InscricaoServiceImpl(alunoRepo, cursoRepo, inscricaoRepo);

		System.out.println(">>> Sistema iniciado e pronto para uso! <<<");

		// --- LOOP PRINCIPAL (O NOVO CÓDIGO) ---
		int opcao;

		do {

			exibirMenu();

			//Adicionar tratamento de exceção para entrada inválida (ex: digitar texto)
			opcao = scanner.nextInt();
			scanner.nextLine();// Limpa o buffer do scanner

			switch (opcao) {

			case 1:
				cadastrarAlunoUI();
				break;

			case 2:
				listarAlunosUI();
				break;

			case 3:
				cadastrarCursoUI();
				break;

			case 4:
				listarCursosUI();
				break;

			case 5:
				realizarInscricaoUI();
				break;

			case 6:
				cancelarInscricaoUI();
				break;

			case 7:
				listarInscricoesDeAlunoUI();
				break;

			case 9:
				break;
			default:
				System.out.println("Opcao inválida. Por favor, tenten novamente.");
				break;
			}

		} while (opcao != 9);

		System.out.println("Sistema finalizado.");
	}

	/**
	 * Exibe o menu principal de opções para o usuário.
	 */
	private static void exibirMenu() {
		System.out.println("\n--- MENU PRINCIPAL ---");
		System.out.println("1. Cadastrar Novo Aluno");
		System.out.println("2. Listar Todos os Alunos");
		System.out.println("3. Cadastrar Novo Curso");
		System.out.println("4. Listar Todos os Cursos");
		System.out.println("5. Realizar Inscrição");
		System.out.println("6. Cancelar Inscrição");
		System.out.println("7. Listar Inscrições de um Aluno");
		System.out.println("9. Sair \n");
		
		System.out.print("Escolha uma opção: \n");
	}

	/**
	 * Pega os dados do usuário e chama o serviço para cadastrar um novo aluno.
	 */
	private static void cadastrarAlunoUI() {
		System.out.println("--- Cadastro de Aluno ---");

		System.out.println("Digite o nome do aluno: ");
		String nome = scanner.nextLine();
		System.out.println("Digite o email do aluno: ");
		String email = scanner.nextLine();

		Aluno novoAluno = inscricaoService.cadastrarAluno(nome, email);

		System.out.println("-----------------------------------------");
		System.out.println("SUCESSO! Aluno cadastrado.");
		System.out.println("Matrícula Gerada: " + novoAluno.getIdMatricula());
		System.out.println("-----------------------------------------");
	}

	/**
	 * Busca e exibe todos os alunos cadastrados no sistema.
	 */
	private static void listarAlunosUI() {

		List<Aluno> alunos = inscricaoService.listarAlunos();

		if (alunos.isEmpty()) {
			System.out.println("Nenum aluno cadastrado no sistema.");
			return;
		}

		for (Aluno aluno : alunos) {
			System.out.println("Matricula: " + aluno.getIdMatricula() + " | Nome: " + aluno.getNome());
		}
		System.out.println("--------------------------");
	}

	/**
	 * Pega os dados do usuário e chama o serviço para cadastrar um novo curso.
	 */
	private static void cadastrarCursoUI() {
		System.out.println("--- Cadastro de Curso ---");

		System.out.println("Digite o código do curso: ");
		String codigo = scanner.nextLine();
		System.out.println("Digite o nome do curso: ");
		String nome = scanner.nextLine();
		System.out.println("Digite o nome do instrutor: ");
		String instrutor = scanner.nextLine();
		System.out.println("Informe o total de vagas: ");
		int vagas = scanner.nextInt();
		scanner.nextLine();

		Curso novoCurso = inscricaoService.cadastrarCurso(codigo, nome, instrutor, vagas);

		if (novoCurso != null) {
			System.out.println("-----------------------------------------");
			System.out.println("SUCESSO! Curso cadastrado.");
			System.out.println("Código: " + novoCurso.getCodigo() + " | Nome: " + novoCurso.getNome());
			System.out.println("-----------------------------------------");
		}
	}

	/**
	 * Busca e exibe todos os cursos cadastrados no sistema.
	 */
	private static void listarCursosUI() {
		List<Curso> cursos = inscricaoService.listarCursos();

		if (cursos.isEmpty()) {
			System.out.println("Nenum curso cadastrado no sistema.");
			return;
		}

		for (Curso curso : cursos) {
			System.out.println("Código: " + curso.getCodigo() + " | Nome: " + curso.getNome() + " | Vagas disponíveis: "
					+ curso.getVagasDisponiveis());
		}
		System.out.println("--------------------------");
	}

	/**
	 * Pega os IDs do aluno e curso e chama o serviço para realizar a inscrição.
	 */
	private static void realizarInscricaoUI() {
		System.out.println("\n--- Realizar Inscrição ---");

		System.out.print("Digite a matrícula do aluno: ");
		int matricula = scanner.nextInt();
		scanner.nextLine();
		System.out.print("Digite o código do curso: ");
		String codigo = scanner.nextLine();

		Inscricao novaInscricao = inscricaoService.realizarInscricao(matricula, codigo);

		if (novaInscricao != null) {
			System.out.println("-----------------------------------------");
			System.out.println("SUCESSO: Inscrição realizada!");
			System.out.println("Aluno: " + novaInscricao.getAluno().getNome());
			System.out.println("Curso: " + novaInscricao.getCurso().getNome());
			System.out.println("Data: " + novaInscricao.getDataInscricao());
			System.out.println("-----------------------------------------");
		}
	}

	/**
	 * Pega os IDs do aluno e curso e chama o serviço para cancelar a inscrição.
	 */
	private static void cancelarInscricaoUI() {
		System.out.println("\n--- Cancelar Inscrição ---");

		System.out.print("Digite a matrícula do aluno: ");
		int matricula = scanner.nextInt();
		scanner.nextLine();
		System.out.print("Digite o código do curso: ");
		String codigo = scanner.nextLine();

		boolean sucesso = inscricaoService.cancelarInscricao(matricula, codigo);

		if (sucesso) {
			System.out.println("-----------------------------------------");
			System.out.println("SUCESSO: Inscrição cancelada.");
			System.out.println("-----------------------------------------");
		}
	}
	/**
	 * Pega a matrícula do aluno e exibe todas as suas inscrições ativas.
	 */
	private static void listarInscricoesDeAlunoUI() {
		System.out.println("\n--- Listar Inscrições por Aluno ---");

		System.out.print("Digite a matrícula do aluno: ");
		int matricula = scanner.nextInt();

		List<Inscricao> inscricoesDoAluno = inscricaoService.listarInscricoesDoAluno(matricula);

		if (inscricoesDoAluno.isEmpty()) {
			System.out.println("Nenhuma inscrição encontrada para este aluno.");
			return;
		}

		String nomeDoAluno = inscricoesDoAluno.get(0).getAluno().getNome();
		System.out.println("\n--- Inscrições de: " + nomeDoAluno + " ---");

		for (Inscricao inscricao : inscricoesDoAluno) {
			System.out.println("-> Curso: " + inscricao.getCurso().getNome() + " (Código: "
					+ inscricao.getCurso().getCodigo() + ")" + " | Data da Inscrição: " + inscricao.getDataInscricao());
		}
	}

}