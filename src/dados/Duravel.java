package dados;

public class Duravel extends Doacao {
	private TipoDuravel tipoDuravel;

	public Duravel(String descricao, double valor, int quantidade, Doador doador, TipoDuravel tipoDuravel) {
		super(descricao, valor, quantidade, doador);
		this.tipoDuravel = tipoDuravel;
	}

	public TipoDuravel getTipo() {
		return tipoDuravel;
	}

	@Override
	public String geraResumo() {
		return getDescricao() + "," + getValor() + "," + getQuantidade() + "," + tipoDuravel + "," + getDoador().getNome() + "," + getDoador().getEmail();
	}

}
