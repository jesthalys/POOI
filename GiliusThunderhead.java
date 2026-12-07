public class GiliusThunderhead extends Guerreiro {
    public GiliusThunderhead() {
        super("Gilius-Thunderhead", Elemento.TROVAO, "Guerreiro anão que usa magia de relâmpago. Mais forte no Reino do Trovão.");
    }

    @Override
    protected void lancarMagia(Elemento elemReino) {
        System.out.println(getNome() + " usou Magia de Relâmpago no reino de " + elemReino.getNome() + "! Raios cortam o céu.");
    }
}