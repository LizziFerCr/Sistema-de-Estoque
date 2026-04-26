package model;

public class ProdutoEletronico extends Produto{
	private int garantiaMeses;

	public ProdutoEletronico(String cod, String nome, int quantidade, double preco, int garantiaMeses) {
		super(cod, nome, quantidade, preco);
		this.garantiaMeses = garantiaMeses;
	}
	
	@Override
	public String exibirDetalhes() {
		 StringBuilder info = new StringBuilder();
		 info.append("-----------------------\n");
		 info.append("Cod: ").append(getCodigo()).append("\n");
		 info.append("Nome: ").append(getNome()).append("\n");
		 info.append("Garantia: ").append(getGarantiaMeses()).append(" meses\n");
		 info.append("Estoque: ").append(getQuantidade()).append("\n");
		 info.append("Preço: R$ ").append(getPreco()).append("\n");
		 info.append("-----------------------");
		return info.toString();
	}
	
	public boolean possuiGarantiaEstendida(){
		return true;
	}
	
	//get
	public int getGarantiaMeses() {
		return garantiaMeses;
	}
	

}
