package model;

public abstract class Produto {
	private final String codigo;
	private String nome;
	private int quantidade;
	private double preco;
	private static int totalProdutos;
	
	//contrutor
	public Produto(String cod, String nome,int quantidade, double preco){
		this.codigo = cod;
		this.nome = nome;
		this.quantidade = quantidade;
		this.preco = preco;
		Produto.totalProdutos++;
		}
	
	//Método final - entrada de estoque deve ser somente positiva
	public final void entradaEstoque(int quantidade) {
		if(quantidade <= 0){
			System.out.println("INSIRA VALOR VÁLIDO");
		}else {
			this.quantidade += quantidade;
		}
		
	}
	
	//Método abstract - exibirDetalhes -> exibe informações do produto
	public abstract String exibirDetalhes();
	
	//Método estático  - getTotalProdutos() - retorna quantidade de produtos criados
	public static int getTotalProdutos() {
		return totalProdutos;
	}
	
	//Sobrecarga
	public void saidaEstoque(int quantidade) {
		setQuantidade(getQuantidade() - quantidade);
	}
	public void saidaEstoque(int quantidade, boolean permitirZerar) {
		if(permitirZerar){
			setQuantidade(getQuantidade()-quantidade);
		}else {
			if(getQuantidade()-quantidade > 0) {
				setQuantidade(getQuantidade()-quantidade);
			}
		}
	}

	//getters
	public String getNome() {
		return nome;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public double getPreco() {
		return preco;
	}
	public String getCodigo() {
		return codigo;
	}
	
	//setters
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setQuantidade(int quantidade) {
		if(quantidade >= 0) {
			this.quantidade = quantidade;
		}else {
			System.out.println("Erro: quantidade não pode ser negativa");
		}
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	
	
	
}
