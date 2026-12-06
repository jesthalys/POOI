public class TyrisFlare extends Guerreiro {

    public TyrisFlare() {
        super("Tyris-Flare",
              Elemento.FOGO,
              "Guerreira amazona que usa magia de fogo. Suas chamas têm maior efeito no Reino do Fogo.");
    }

    @Override
    protected void lancarMagia(Elemento elementoDoReino, boolean afinidade) {
        System.out.println("   ** " + getNome() + " libera a MAGIA DE FOGO! "
                + "Chamas envolvem o campo de batalha! [reino: " + elementoDoReino.getNome() + "]");
    }
}
