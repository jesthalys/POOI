public enum Elemento {
    TERRA("Terra"),
    FOGO("Fogo"),
    TROVAO("Trovão");

    private String nome;

    Elemento(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}