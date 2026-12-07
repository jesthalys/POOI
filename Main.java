import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ExpedicaoDAO dao = new ExpedicaoDAO();

        Reliquia coracaoPedra = new Reliquia(
            "Coração de Pedra",
            "Uma pedra escura esculpida em forma de coração, guardada no interior da fortaleza do Reino da Terra.",
            10
        );
        Reliquia rubiChama = new Reliquia(
            "Rubi da Chama",
            "Uma gema vermelha cujo brilho lembra uma brasa, protegida pela Mestra do Fogo.",
            20
        );
        Reliquia cristalTempestade = new Reliquia(
            "Cristal da Tempestade",
            "Um cristal translúcido atravessado por veios que lembram relâmpagos, guardado no Reino do Trovão.",
            30
        );

        Mestre mestreTerra = new Mestre("Mestre da Terra");
        Mestre mestraFogo = new Mestre("Mestra do Fogo");
        Mestre mestreTrovao = new Mestre("Mestre do Trovão");

        List<Reino> reinos = new ArrayList<>();
        reinos.add(new Reino("Reino da Terra", Elemento.TERRA, mestreTerra, coracaoPedra));
        reinos.add(new Reino("Reino do Fogo", Elemento.FOGO, mestraFogo, rubiChama));
        reinos.add(new Reino("Reino do Trovão", Elemento.TROVAO, mestreTrovao, cristalTempestade));

        List<Guerreiro> guerreiros = new ArrayList<>();
        guerreiros.add(new AxBattler());
        guerreiros.add(new TyrisFlare());
        guerreiros.add(new GiliusThunderhead());

        for (Guerreiro guerreiro : guerreiros) {
            Expedicao.executar(guerreiro, reinos, dao);
        }

        dao.exibirRanking();
    }
}
