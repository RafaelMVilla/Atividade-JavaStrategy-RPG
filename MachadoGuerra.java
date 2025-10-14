public class MachadoGuerra implements WeaponStrategy {
    public String nome() { return "Machado de Guerra"; }
    public int dano() { return 18; }

    public void atacar(String nomePersonagem, String alvo) {
        System.out.println(nomePersonagem + " desfere um golpe pesado em " + alvo + " com o " + nome() + "! 🪓 Dano: " + dano());
    }
}