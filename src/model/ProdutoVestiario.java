package model;

// Ajuste no nome da classe para bater com o documento
public class ProdutoVestiario extends Produto {
	private String tamanho, material;

	public ProdutoVestiario(String cod, String nome, int quantidade, double preco, String tamanho, String material) {
		super(cod, nome, quantidade, preco);
		this.material = material;
		this.tamanho = tamanho;
	}

	@Override
	public String exibirDetalhes() {
		 StringBuilder info = new StringBuilder();
		 info.append("-----------------------\n");
		 info.append("Cod:  ").append(getCodigo()).append("\n");
		 info.append("Nome: ").append(getNome()).append("\n");
		 info.append("Tamanho: ").append(getTamanho()).append("\n");
		 info.append("Material: ").append(getMaterial()).append("\n");
		 info.append("Estoque: ").append(getQuantidade()).append("\n");
		 info.append("Preço: R$ ").append(getPreco()).append("\n");
		 info.append("-----------------------");

		return info.toString();
	}
	
	public double calcularPrecoPromocional(double percentual) {
		double valorDesconto = getPreco() * (percentual / 100);
		return getPreco() - valorDesconto;
	}

	// get
	public String getTamanho() {
		return tamanho;
	}
	public String getMaterial() {
		return material;
	}
}