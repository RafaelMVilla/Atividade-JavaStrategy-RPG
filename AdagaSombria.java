public class AdagaSombria implements WeaponStrategy {
    public String nome() { return "Adaga Sombria"; }
    public int dano() { return 10; }

    public void atacar(String nomePersonagem, String alvo) {
        System.out.println(nomePersonagem + " atinge " + alvo + " com a " + nome() + "! 🗡️ Dano: " + dano());
    }
}