public class Reino {
    private String nome;
    private Elemento elemento;
    private Mestre mestre;
    private Reliquia reliquia;

    public Reino(String nome, Elemento elemento, Mestre mestre, Reliquia reliquia) {
        this.nome = nome;
        this.elemento = elemento;
        this.mestre = mestre;
        this.reliquia = reliquia;
    }

    public String getNome() {
        return nome;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public Mestre getMestre() {
        return mestre;
    }

    public Reliquia getReliquia() {
        return reliquia;
    }
}