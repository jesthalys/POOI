public class AxBattler extends Guerreiro {
    public AxBattler() {
        super("Ax-Battler", Elemento.TERRA, "Guerreiro bárbaro que usa magia vulcânica. Mais forte no Reino da Terra.");
    }

    @Override
    protected void lancarMagia(Elemento elemReino) {
        System.out.println(getNome() + " usou Magia Vulcânica no reino de " + elemReino.getNome() + "! O chão racha e lava jorra.");
    }
}