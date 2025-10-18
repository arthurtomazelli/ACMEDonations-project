package dados;

public class Perecivel extends Doacao {
	private int validade;
	private TipoPerecivel tipoPerecivel;

	public Perecivel(String descricao, double valor, int quantidade, Doador doador,TipoPerecivel tipoPerecivel, int validade) {
		super(descricao, valor, quantidade, doador);
		this.tipoPerecivel = tipoPerecivel;
		this.validade = validade;
	}

	public int getValidade() {
		return validade;
	}

	public TipoPerecivel getTipoPerecivel() {
		return tipoPerecivel;
	}

	@Override
	public String geraResumo() {
		return getDescricao() + "," + getValor() + "," + getQuantidade() + "," + tipoPerecivel + "," + getDoador().getNome() + "," + getDoador().getEmail();
	}

}
