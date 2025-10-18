package dados;

public enum TipoDuravel {
	ROUPA("ROUPA"),
	BRINQUEDO("BRINQUEDO"),
	ELETRODOMESTICO("ELETRODOMESTICO"),
	MOVEL("MOVEL");

	private String nome;

	private TipoDuravel(String nome) {
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

	public static TipoDuravel getTipoDuravel(String tipo){
		if(tipo.equals(ROUPA.getNome())){
			return ROUPA;
		} else if(tipo.equals(BRINQUEDO.getNome())){
			return BRINQUEDO;
		} else if(tipo.equals(ELETRODOMESTICO.getNome())){
			return ELETRODOMESTICO;
		} else if(tipo.equals(MOVEL.getNome())){
			return MOVEL;
		} 

		return null;
	}
}
