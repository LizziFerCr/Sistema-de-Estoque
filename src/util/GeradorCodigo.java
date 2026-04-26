package util;

public class GeradorCodigo {
	private static int sequencial = 1;
	
	public static String gerarCodigo(String prefixo) {
		String cod;
		cod = prefixo + "-" + String.format("%03d", sequencial);
		sequencial++; // Aumenta para o próximo produto
		return cod;
	}

}