public abstract class Guerreiro extends Combatente {
    public static final int ENERGIA_INICIAL = 9;
    public static final int BONUS_AFINIDADE = 2;
    public static final int BONUS_NORMAL = 1;

    private Elemento elemento;
    private String descricao;
    private int energia;
    private boolean magiaDisponivel;

    public Guerreiro(String nome, Elemento elemento, String descricao) {
        super(nome);
        this.elemento = elemento;
        this.descricao = descricao;
        this.energia = ENERGIA_INICIAL;
        this.magiaDisponivel = true;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getEnergia() {
        return energia;
    }

    public boolean isMagiaDisponivel() {
        return magiaDisponivel;
    }

    public boolean estaVivo() {
        return energia > 0;
    }

    public void reduzirEnergia(int pontos) {
        energia -= pontos;
        if (energia < 0) {
            energia = 0;
        }
    }

    public int usarMagia(Elemento elemReino) {
        magiaDisponivel = false;
        boolean temAfinidade = (elemReino == elemento);
        int bonus = temAfinidade ? BONUS_AFINIDADE : BONUS_NORMAL;

        lancarMagia(elemReino);

        if (temAfinidade) {
            System.out.println("Bônus de força: +" + bonus + " (afinidade com o reino!)");
        } else {
            System.out.println("Bônus de força: +" + bonus);
        }

        return bonus;
    }

    protected abstract void lancarMagia(Elemento elemReino);
}