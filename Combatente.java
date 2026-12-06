import java.util.Random;

public abstract class Combatente {
    private static final Random SORTEIO = new Random();
    public static final int FORCA_MAXIMA = 6;

    private final String nome;

    public Combatente(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public int atacar() {
        return SORTEIO.nextInt(FORCA_MAXIMA) + 1;
    }
}
