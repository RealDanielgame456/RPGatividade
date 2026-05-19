// Nome: João Daneil Moreira de Miranda Ribeiro
// RA: 12619324477

public class Personagem {
    String nome;
    String classe;
    int nivel;
    int pontosDeVida;
    int pontosDeVidaMaximos;
    int ataque;
    int defesa;

    void atacar(Personagem alvo) {
        int dano = ataque - alvo.defesa;
        if (dano < 1) dano = 1;
        alvo.receberDano(dano);
    }

    void receberDano(int dano) {
        pontosDeVida -= dano;
        if (pontosDeVida < 0) pontosDeVida = 0;
    }

    void curar(int valor) {
        pontosDeVida += valor;
        if (pontosDeVida > pontosDeVidaMaximos) {
            pontosDeVida = pontosDeVidaMaximos;
        }
    }

    boolean estaVivo() {
        return pontosDeVida > 0;
    }

    void subirNivel() {
        nivel++;
        ataque += 5;
        defesa += 3;
        pontosDeVidaMaximos += 10;
        pontosDeVida = pontosDeVidaMaximos;
    }

    void exibirStatus() {
        System.out.println("[" + nome + " - " + classe + " Nv." + nivel + "] HP: " + pontosDeVida + "/" + pontosDeVidaMaximos + " | ATK: " + ataque + " | DEF: " + defesa);
    }

    public static void main(String[] args) {
        Personagem heroi = new Personagem();
        heroi.nome = "Aragorn";
        heroi.classe = "Guerreiro";
        heroi.nivel = 5;
        heroi.pontosDeVidaMaximos = 100;
        heroi.pontosDeVida = 100;
        heroi.ataque = 35;
        heroi.defesa = 20;

        Personagem inimigo = new Personagem();
        inimigo.nome = "Orc Selvagem";
        inimigo.classe = "Inimigo";
        inimigo.nivel = 3;
        inimigo.pontosDeVidaMaximos = 60;
        inimigo.pontosDeVida = 60;
        inimigo.ataque = 25;
        inimigo.defesa = 10;

        heroi.atacar(inimigo);
        inimigo.atacar(heroi);
        heroi.exibirStatus();
        inimigo.exibirStatus();
    }
}
