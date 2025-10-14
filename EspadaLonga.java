// Arma concreta 1
public class EspadaLonga implements WeaponStrategy {
    public String nome() { return "Espada Longa"; }
    public int dano() { return 15; }

    public void atacar(String nomePersonagem, String alvo) {
        System.out.println(nomePersonagem + " ataca " + alvo + " com a " + nome() + "! ⚔️ Dano: " + dano());
    }
}
