package service;
import java.util.List;
import model.Produto;

import java.util.ArrayList;
import java.util.HashMap;

public class Estoque {
	private HashMap<String,Produto> produtosMap = new HashMap<>();//LOCALIZAR PRODUTO PELO CÓDIGO
	private List<Produto> produtosList;//PERCORRER PARA LISTAGENS E ORDENAÇÕES 
	
	//proibido cadastro com cod repetido
	//atualizar HasMap e List ao mesmo tempo
	public boolean cadastrarProduto(Produto produto) {
		if(produtosMap.containsKey(produto.getCodigo())) {
			return false;
		}
		produtosMap.put(produto.getCodigo(), produto);
		produtosList.add(produto);
		return true;
	}

	public Produto buscarProdutoPorCodigo(String codigo) {
		return produtosMap.get(codigo);
	}
	
	public boolean removerProduto(String codigo) {
		Produto produtoRemovido = produtosMap.remove(codigo);
		if(produtoRemovido != null) {
			produtosList.remove(produtoRemovido);
			return true;
		}
		
		return false;
	}
	
	public boolean registrarEntrada(String codigo, int quantidade) {
        Produto produto = buscarProdutoPorCodigo(codigo);
        if (produto != null) {
            produto.entradaEstoque(quantidade);
            return true;
        }
        return false;
    }

    public boolean registrarSaida(String codigo, int quantidade) {
        Produto produto = buscarProdutoPorCodigo(codigo);
        
        // Verifica existência e impede saída maior que a quantidade disponível
        if (produto != null && produto.getQuantidade() >= quantidade) {
            produto.saidaEstoque(quantidade);
            return true;
        }
        return false;
    }

    public List<Produto> listarProdutos() {
        return produtosList;
    }

    public String gerarRelatorioGeral() {
        StringBuilder relatorio = new StringBuilder();
        
        for (Produto produto : produtosList) {
            relatorio.append(produto.exibirDetalhes()).append("\n");
        }
        
        return relatorio.toString();
    }

    public List<Produto> listarProdutosComEstoqueBaixo(int limite) {
        List<Produto> produtosBaixoEstoque = new ArrayList<>();
        
        for (Produto produto : produtosList) {
            if (produto.getQuantidade() < limite) {
                produtosBaixoEstoque.add(produto);
            }
        }
        
        return produtosBaixoEstoque;
    }
}
