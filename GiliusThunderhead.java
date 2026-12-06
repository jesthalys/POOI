public class GiliusThunderhead extends Guerreiro {

    public GiliusThunderhead() {
        super("Gilius-Thunderhead",
              Elemento.TROVAO,
              "Guerreiro anão que usa magia de relâmpago. Seu poder tem maior efeito no Reino do Trovão.");
    }

    @Override
    protected void lancarMagia(Elemento elementoDoReino, boolean afinidade) {
        System.out.println("   ** " + getNome() + " convoca a MAGIA DE RELÂMPAGO! "
                + "Raios cortam o céu! [reino: " + elementoDoReino.getNome() + "]");
    }
}
