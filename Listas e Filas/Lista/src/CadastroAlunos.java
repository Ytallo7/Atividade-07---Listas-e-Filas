import java.util.Scanner;

class Aluno {
    String nome;
    String matricula;
    String dataNascimento;

    public Aluno(String nome, String matricula, String dataNascimento) {
        this.nome = nome;
        this.matricula = matricula;
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Matrícula: " + matricula + " | Data Nascimento: " + dataNascimento;
    }
}

public class CadastroAlunos {
    private static final int MAX = 100;
    private static Aluno[] alunos = new Aluno[MAX];
    private static int qtd = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== MENU ALUNOS =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Pesquisar por matrícula");
            System.out.println("4 - Remover por matrícula");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> cadastrar(sc);
                case 2 -> listar();
                case 3 -> pesquisar(sc);
                case 4 -> remover(sc);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }

    private static void cadastrar(Scanner sc) {
        if (qtd >= MAX) {
            System.out.println("Limite de alunos atingido!");
            return;
        }
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();
        System.out.print("Data de Nascimento: ");
        String data = sc.nextLine();

        alunos[qtd++] = new Aluno(nome, matricula, data);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void listar() {
        if (qtd == 0) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        System.out.println("\n--- Lista de Alunos ---");
        for (int i = 0; i < qtd; i++) {
            System.out.println(alunos[i]);
        }
    }

    private static void pesquisar(Scanner sc) {
        System.out.print("Digite a matrícula: ");
        String mat = sc.nextLine();
        for (int i = 0; i < qtd; i++) {
            if (alunos[i].matricula.equals(mat)) {
                System.out.println("Aluno encontrado: " + alunos[i]);
                return;
            }
        }
        System.out.println("Aluno não encontrado!");
    }

    private static void remover(Scanner sc) {
        System.out.print("Digite a matrícula: ");
        String mat = sc.nextLine();
        for (int i = 0; i < qtd; i++) {
            if (alunos[i].matricula.equals(mat)) {
                System.out.println("Removendo: " + alunos[i]);
                
                for (int j = i; j < qtd - 1; j++) {
                    alunos[j] = alunos[j + 1];
                }
                alunos[--qtd] = null;
                return;
            }
        }
        System.out.println("Aluno não encontrado!");
    }
}