
public class Reliquia {
	private String nome;
	private String descricao;
	private int valor;
	
	public Reliquia(String nome, String descricao, int valor) {
		this.setNome(nome);
		this.setDescricao(descricao);
		this.setValor(valor);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getValor() {
		return valor;
	}

	public void setValor(int valor) {
		this.valor = valor;
	}
	
	@Override
	public String toString() {
		return nome + " (" + valor + "pts) - " + descricao;
	}
	

}
