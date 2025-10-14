// Arma concreta 3
public class CajadoArcano implements WeaponStrategy {
    public String nome() { return "Cajado Arcano"; }
    public int dano() { return 10; }

    public void atacar(String nomePersonagem, String alvo) {
        System.out.println(nomePersonagem + " lança uma magia de fogo em " + alvo + " usando o " + nome() + "! 🔥 Dano: " + dano());
    }
}
