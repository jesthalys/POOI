import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Expedicao {

    public static void executar(Guerreiro guerreiro, List<Reino> reinos, ExpedicaoDAO dao) {
        System.out.println("\n==========================================");
        System.out.println("INICIANDO EXPEDIÇÃO: " + guerreiro.getNome());
        System.out.println("==========================================");

        List<Reliquia> reliquiasConquistadas = new ArrayList<>();
        
        List<Reino> ordemReinos = new ArrayList<>(reinos);
        Collections.shuffle(ordemReinos);

        for (Reino reino : ordemReinos) {
            if (!guerreiro.estaVivo()) {
                break;
            }
            Confronto.iniciarDuelo(guerreiro, reino, reliquiasConquistadas);
        }

        int pontuacaoTotal = 0;
        System.out.println("\n--- Resumo da Expedição de " + guerreiro.getNome() + " ---");
        if (reliquiasConquistadas.isEmpty()) {
            System.out.println("Nenhuma relíquia conquistada.");
        } else {
            for (Reliquia r : reliquiasConquistadas) {
                System.out.println("- " + r);
                pontuacaoTotal += r.getValor();
            }
        }

        String resultado;
        if (!guerreiro.estaVivo()) {
            resultado = "derrota por morte do guerreiro";
        } else if (reliquiasConquistadas.size() >= 2) {
            resultado = "Vitória";
        } else {
            resultado = "derrota por relíquias insuficientes";
        }

        System.out.println("Pontuação Final: " + pontuacaoTotal + " | Resultado: " + resultado);

        dao.salvarResultado(guerreiro.getNome(), pontuacaoTotal, resultado);
    }
}
