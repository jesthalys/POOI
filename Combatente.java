import java.util.Random;

public abstract class Combatente {
    public static final int FORCA_MAXIMA = 6;
    private static Random rand = new Random();

    private String nome;

    public Combatente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int atacar() {
        return rand.nextInt(FORCA_MAXIMA) + 1;
    }
}