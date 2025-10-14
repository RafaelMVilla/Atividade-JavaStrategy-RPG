import java.util.*;

public class RPGMain {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Personagem> personagens = new ArrayList<>();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== MENU RPG ===");
            System.out.println("1. Criar personagem");
            System.out.println("2. Listar personagens");
            System.out.println("3. Equipar arma");
            System.out.println("4. Atacar");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            String opcao = sc.nextLine();
            System.out.println("\n");

            switch (opcao) {
                case "1": criarPersonagem(); break;
                case "2": listar(); break;
                case "3": equiparArma(); break;
                case "4": atacar(); break;
                case "0": System.out.println("Saindo..."); return;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private static void criarPersonagem() {
        System.out.print("Nome do personagem: ");
        String nome = sc.nextLine();
        System.out.print("HP inicial: ");
        int hp = Integer.parseInt(sc.nextLine());
        personagens.add(new Personagem(nome, hp));
        System.out.println("Personagem criado com sucesso!");
    }

    private static void listar() {
        if (personagens.isEmpty()) {
            System.out.println("Nenhum personagem criado.");
            return;
        }
        for (int i = 0; i < personagens.size(); i++) {
            System.out.println((i + 1) + ") " + personagens.get(i));
        }
    }

    private static void equiparArma() {
        if (personagens.isEmpty()) { System.out.println("\nCrie um personagem primeiro."); return; }
        listar();
        System.out.print("\nEscolha o número do personagem: ");
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        if (idx < 0 || idx >= personagens.size()) { System.out.println("Inválido."); return; }

        System.out.println("\nEscolha a arma:");
        System.out.println("1. Espada Longa (dano 15)");
        System.out.println("2. Arco Élfico (dano 12)");
        System.out.println("3. Cajado Arcano (dano 10)");
        System.out.println("4. Adaga Sombria (dano 10)");
        System.out.println("5. Machado de Guerra (dano 18)");
        System.out.print("Opção: ");
        String op = sc.nextLine();

        WeaponStrategy arma = null;
        switch (op) {
            case "1": arma = new EspadaLonga(); break;
            case "2": arma = new ArcoElfico(); break;
            case "3": arma = new CajadoArcano(); break;
            case "4": arma = new AdagaSombria(); break;
            case "5": arma = new MachadoGuerra(); break;
            default:
                System.out.println("Arma inválida.");
                return;
        }
        personagens.get(idx).equiparArma(arma);
    }

    private static void atacar() {
        if (personagens.isEmpty()) { System.out.println("\nCrie um personagem primeiro."); return; }
        listar();
        System.out.print("\nEscolha o número do personagem que vai atacar: ");
        int idx = Integer.parseInt(sc.nextLine()) - 1;
        if (idx < 0 || idx >= personagens.size()) { System.out.println("Inválido."); return; }

        System.out.print("\nDigite o nome do alvo (ex: 'Orc'): ");
        String alvo = sc.nextLine();
        personagens.get(idx).atacar(alvo);
    }
}
