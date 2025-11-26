package exceptions;

/**
 * Exceção customizada para violações de regras de negócio.
 * Lançada quando um número negativo ou zero é encontrado.
 */
public class MinhaExcecao extends Exception {
    
    public MinhaExcecao(String mensagem) {
        super(mensagem);
    }
    
    public MinhaExcecao(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
    
    /**
     * Valida se o número atende às regras de negócio.
     * Apenas números positivos são permitidos.
     * @throws MinhaExcecao Se o número for negativo ou zero
     */
    public static void validarNumero(int numero) throws MinhaExcecao {
        if (numero <= 0) {
            throw new MinhaExcecao("Erro: número não permitido pela regra de negócio.");
        }
    }
}



