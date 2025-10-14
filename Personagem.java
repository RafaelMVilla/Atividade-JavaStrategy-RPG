// Classe que representa o personagem
public class Personagem {
    private String nome;
    private int hp;
    private WeaponStrategy arma; // aqui aplicamos o Strategy

    public Personagem(String nome, int hp) {
        this.nome = nome;
        this.hp = hp;
    }

    public String getNome() { return nome; }
    public int getHp() { return hp; }

    public void equiparArma(WeaponStrategy arma) {
        this.arma = arma;
        System.out.println(nome + " equipou " + arma.nome() + ".");
    }

    public void atacar(String alvo) {
        if (arma == null) {
            System.out.println(nome + " está desarmado! ❌");
        } else {
            arma.atacar(nome, alvo);
        }
    }

    @Override
    public String toString() {
        return nome + " (HP: " + hp + ", Arma: " + (arma == null ? "Nenhuma" : arma.nome()) + ")";
    }
}
