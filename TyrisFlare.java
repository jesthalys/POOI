public class TyrisFlare extends Guerreiro {
    public TyrisFlare() {
        super("Tyris-Flare", Elemento.FOGO, "Guerreira amazona que usa magia de fogo. Mais forte no Reino do Fogo.");
    }

    @Override
    protected void lancarMagia(Elemento elemReino) {
        System.out.println(getNome() + " usou Magia de Fogo no reino de " + elemReino.getNome() + "! Chamas envolvem a arena.");
    }
}