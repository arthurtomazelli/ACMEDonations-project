package dados;

public enum TipoPerecivel {
	ALIMENTO("ALIMENTO"),
	MEDICAMENTO("MEDICAMENTO");

	private String nome;

	private TipoPerecivel(String nome){
		this.nome = nome;
	}

	public String getNome(){
		return nome;
	}

	public static TipoPerecivel getTipoPerecivel(String tipo){
		if(tipo.equals(ALIMENTO.getNome())){
			return ALIMENTO;
		} else if(tipo.equals(MEDICAMENTO.getNome())){
			return MEDICAMENTO;
		} 

		return null;
	}
}
