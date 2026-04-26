package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ProdutoAlimenticio extends Produto {
	private String dataValidade;

	public ProdutoAlimenticio(String cod, String nome, int quantidade, double preco, String dataValidade) {
		super(cod, nome, quantidade, preco);
		this.dataValidade = dataValidade;
	}

	@Override
	public String exibirDetalhes() {
		 StringBuilder info = new StringBuilder();
		 info.append("-----------------------\n");
		 info.append("Cod:  ").append(getCodigo()).append("\n");
		 info.append("Nome: ").append(getNome()).append("\n");
		 info.append("Validade: ").append(getDataValidade()).append("\n");
		 info.append("Estoque: ").append(getQuantidade()).append("\n");
		 info.append("Preço: R$ ").append(getPreco()).append("\n");
		 info.append("-----------------------");

		return info.toString();
	}
	
	public boolean estaVencido() {
		// Pegar a data atual
		LocalDate hoje = LocalDate.now();
		// Formatar a data no padrão brasileiro
		DateTimeFormatter dataFormatada = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		// Converter a String em LocalDate
		LocalDate dataConvertida = LocalDate.parse(this.dataValidade, dataFormatada);
		
		// Compara: se hoje for DEPOIS da data de validade, então ESTÁ VENCIDO (true)
		if(hoje.isAfter(dataConvertida) || hoje.isEqual(dataConvertida)) {
			return true; 
		} else {
			return false; // Se hoje for antes, ainda está na validade (false)
		}
	}

	public String getDataValidade() {
		return dataValidade;
	}
}
