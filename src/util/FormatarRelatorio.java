package util;

import java.util.List;
import model.Produto;

public class FormatarRelatorio {

    public static String formatarProduto(Produto produto) {
        if (produto == null) {
            return "Produto não encontrado.";
        }
        return produto.exibirDetalhes();
    }

    public static String formatarListaProdutos(List<Produto> produtos) {
        if (produtos.isEmpty()) {
            return "Nenhum produto cadastrado no momento.\n";
        }
        
        StringBuilder texto = new StringBuilder();
        for (Produto p : produtos) {
            texto.append(p.exibirDetalhes()).append("\n");
        }
        return texto.toString();
    }

    public static String formatarRelatorioEstoque(List<Produto> produtos) {
        StringBuilder relatorio = new StringBuilder();
        relatorio.append("----------------------------------------\n");
        relatorio.append("Relatório estoque                       \n");
        relatorio.append("----------------------------------------\n");
        
        relatorio.append(formatarListaProdutos(produtos));
        
        relatorio.append("----------------------------------------\n");

         return relatorio.toString();
    }
}
