import java.util.List;

public class Confronto {
	public static void iniciarDuelo(Guerreiro guerreiro, Reino reino, List<Reliquia> reliquiasConquistadas) {
		Mestre mestre = reino.getMestre();
		System.out.println("\n--- Duelo no " + reino.getNome() + " contra " + mestre.getNome() + "---");
			
		int forcaGuerreiro = guerreiro.atacar();
		int forcaMestre = mestre.atacar();
		System.out.println(guerreiro.getNome() + " atacou com força: " + forcaGuerreiro);
		System.out.println(mestre.getNome() + " atacou com força: " + forcaMestre);
		
		int custoPrevisto = calcularCustoEnergia(forcaGuerreiro, forcaMestre);
		
		if ((guerreiro.getEnergia() - custoPrevisto) <= 0 && guerreiro.isMagiaDisponivel()) {
			System.out.println("[!] " + guerreiro.getNome() + " está prestes a cair e ativa sua magia!");
			int bonus = guerreiro.usarMagia(reino.getElemento());
			forcaGuerreiro += bonus;
			System.out.println("Nova força de " + guerreiro.getNome() + ": " + forcaGuerreiro);
		}
		
		int custoFinal = calcularCustoEnergia(forcaGuerreiro, forcaMestre);
		guerreiro.reduzirEnergia(custoFinal);
		
		if (forcaGuerreiro > forcaMestre) {
			System.out.println("Vitória de " + guerreiro.getNome() + "! (-" + custoFinal + " energia | Restante: " + guerreiro.getEnergia() + ")");
			if (guerreiro.estaVivo()) {
				reliquiasConquistadas.add(reino.getReliquia());
			System.out.println("Relíquia conquistada: " + reino.getReliquia().getNome());		
			}
		}else{
			String motivo = (forcaGuerreiro == forcaMestre) ? "Derrota por empate" : "Derrota por diferença de força";
			System.out.println(motivo + "! (-" + custoFinal + " energia | Restante: " + guerreiro.getEnergia() + ")");
		}
		
		if (!guerreiro.estaVivo()) {
			System.out.println(guerreiro.getNome() + " chegou a 0 de energia e morreu no " + reino.getNome() + "!");
		}
	}
	
	private static int calcularCustoEnergia(int forcaGuerreiro, int forcaMestre) {
		if (forcaGuerreiro > forcaMestre) return 2;
        if (forcaGuerreiro == forcaMestre) return 3;
        return 5;
	}

}

