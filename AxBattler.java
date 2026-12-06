public class AxBattler extends Guerreiro {

    public AxBattler() {
        super("Ax-Battler",
              Elemento.TERRA,
              "Guerreiro bárbaro que usa magia vulcânica. Seu poder tem maior efeito no Reino da Terra.");
    }

    @Override
    protected void lancarMagia(Elemento elementoDoReino, boolean afinidade) {
        System.out.println("   ** " + getNome() + " invoca a MAGIA VULCÂNICA! "
                + "O chão racha e rios de lava jorram! [reino: " + elementoDoReino.getNome() + "]");
    }
}
