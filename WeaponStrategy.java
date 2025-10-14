public interface WeaponStrategy {
    String nome();   // nome da arma
    int dano();      // dano base
    void atacar(String nomePersonagem, String alvo);  // comportamento do ataque
}
