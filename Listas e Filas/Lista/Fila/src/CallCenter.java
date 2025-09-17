import java.util.Scanner;

class Contato {
    String nome;
    String telefone;

    public Contato(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Telefone: " + telefone;
    }
}

class Fila {
    private static final int MAX = 100;
    private Contato[] fila = new Contato[MAX];
    private int inicio = 0, fim = 0, tamanho = 0;

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public boolean isFull() {
        return tamanho == MAX;
    }

    public void enfileirar(Contato c) {
        if (isFull()) {
            System.out.println("Fila cheia!");
            return;
        }
        fila[fim] = c;
        fim = (fim + 1) % MAX;
        tamanho++;
    }

    public Contato desenfileirar() {
        if (isEmpty()) {
            return null;
        }
        Contato c = fila[inicio];
        inicio = (inicio + 1) % MAX;
        tamanho--;
        return c;
    }
}

public class CallCenter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fila fila = new Fila();
        int opcao;

        do {
            System.out.println("\n===== MENU CALL-CENTER =====");
            System.out.println("1 - Inserir Contato");
            System.out.println("2 - Próximo Contato");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    fila.enfileirar(new Contato(nome, telefone));
                    System.out.println("Contato adicionado à fila!");
                }
                case 2 -> {
                    Contato c = fila.desenfileirar();
                    if (c == null) {
                        System.out.println("Fila vazia!");
                    } else {
                        System.out.println("Próximo contato: " + c);
                    }
                }
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}