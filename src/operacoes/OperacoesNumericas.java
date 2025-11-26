package operacoes;

import annotations.Acao;
import annotations.Processar;

/**
 * Classe com operações a serem executadas sobre números via reflexão.
 * Todos os métodos marcados com @Acao serão descobertos e executados automaticamente.
 */
@Processar
public class OperacoesNumericas {
    
    private int totalProcessado = 0;
    
    /**
     * Multiplica o número por 2.
     */
    @Acao
    public void dobrar(int valor) {
        int resultado = valor * 2;
        System.out.println("  - Dobrar: " + valor + " × 2 = " + resultado);
        totalProcessado++;
    }
    
    /**
     * Imprime o valor do número.
     */
    @Acao
    public void imprimir(int valor) {
        System.out.println("  - Imprimir: " + valor);
        totalProcessado++;
    }
    
    /**
     * Adiciona 1 ao número.
     */
    @Acao
    public void incrementar(int valor) {
        int resultado = valor + 1;
        System.out.println("  - Incrementar: " + valor + " + 1 = " + resultado);
        totalProcessado++;
    }
    
    /**
     * Calcula o quadrado do número.
     */
    @Acao
    public void quadrado(int valor) {
        int resultado = valor * valor;
        System.out.println("  - Quadrado: " + valor + "² = " + resultado);
        totalProcessado++;
    }
    
    /**
     * Verifica se o número é par.
     */
    @Acao
    public void ehPar(int valor) {
        boolean par = (valor % 2 == 0);
        System.out.println("  - É Par? " + valor + " -> " + (par ? "SIM" : "NÃO"));
        totalProcessado++;
    }
    
    public int getTotalProcessado() {
        return totalProcessado;
    }
    
    public void resetarContador() {
        totalProcessado = 0;
    }
}

