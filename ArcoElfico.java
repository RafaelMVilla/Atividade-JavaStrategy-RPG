// Arma concreta 2
public class ArcoElfico implements WeaponStrategy {
    public String nome() { return "Arco Élfico"; }
    public int dano() { return 12; }

    public void atacar(String nomePersonagem, String alvo) {
        System.out.println(nomePersonagem + " dispara uma flecha em " + alvo + " com o " + nome() + "! 🏹 Dano: " + dano());
    }
}
