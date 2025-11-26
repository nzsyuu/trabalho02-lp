package processador;

import annotations.Acao;
import annotations.Processar;
import estruturas.ListaEncadeadaGenerica;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Processa elementos de uma estrutura executando métodos anotados com @Acao via reflexão.
 * @param <T> Tipo dos elementos a serem processados
 */
public class ProcessadorEventos<T> {
    
    private ListaEncadeadaGenerica<T> estrutura;
    
    public ProcessadorEventos(ListaEncadeadaGenerica<T> estrutura) {
        this.estrutura = estrutura;
    }
    
    /**
     * Processa elementos usando uma classe anotada com @Processar.
     * Usa reflexão para descobrir métodos @Acao e os executa para cada elemento.
     * @throws IllegalArgumentException Se a classe não estiver anotada com @Processar
     */
    public void processar(Object classeOperacoes) {
        Class<?> classe = classeOperacoes.getClass();
        
        // Verifica se a classe tem a anotação @Processar
        if (!classe.isAnnotationPresent(Processar.class)) {
            throw new IllegalArgumentException(
                "Erro: A classe " + classe.getName() + " não está anotada com @Processar"
            );
        }
        
        // Descobre todos os métodos anotados com @Acao
        List<Method> metodosAcao = descobrirMetodosAcao(classe);
        
        if (metodosAcao.isEmpty()) {
            System.out.println("[AVISO] Nenhum método anotado com @Acao foi encontrado.");
            return;
        }
        
        System.out.println("\nMétodos @Acao descobertos: " + metodosAcao.size());
        for (Method metodo : metodosAcao) {
            System.out.println("  • " + metodo.getName() + "()");
        }
        
        System.out.println("\nProcessando " + estrutura.getTamanho() + " elemento(s)...\n");
        
        // Para cada elemento, executa todos os métodos @Acao
        estrutura.paraCada(elemento -> {
            System.out.println("Elemento: " + elemento);
            for (Method metodo : metodosAcao) {
                executarMetodo(metodo, classeOperacoes, elemento);
            }
            System.out.println();
        });
        
        System.out.println("[OK] Processamento concluído!");
    }
    
    /**
     * Percorre os métodos da classe e retorna apenas os que têm @Acao.
     */
    private List<Method> descobrirMetodosAcao(Class<?> classe) {
        List<Method> metodosAcao = new ArrayList<>();
        
        for (Method metodo : classe.getDeclaredMethods()) {
            if (metodo.isAnnotationPresent(Acao.class)) {
                metodosAcao.add(metodo);
            }
        }
        
        return metodosAcao;
    }
    
    /**
     * Executa um método via reflexão, tratando possíveis exceções.
     */
    private void executarMetodo(Method metodo, Object instancia, T parametro) {
        try {
            // Torna o método acessível (caso seja privado)
            metodo.setAccessible(true);
            // Invoca o método passando o parâmetro
            metodo.invoke(instancia, parametro);
            
        } catch (InvocationTargetException e) {
            // Exceção lançada dentro do método invocado
            System.err.println("  [ERRO] Erro ao executar " + metodo.getName() + "(): " 
                             + e.getCause().getMessage());
            
        } catch (IllegalAccessException e) {
            // Erro de acesso ao método
            System.err.println("  [ERRO] Erro de acesso ao método " + metodo.getName() + "(): " 
                             + e.getMessage());
            
        } catch (IllegalArgumentException e) {
            // Parâmetros incompatíveis
            System.err.println("  [ERRO] Parâmetros incompatíveis para " + metodo.getName() + "(): " 
                             + e.getMessage());
        }
    }
    
    public ListaEncadeadaGenerica<T> getEstrutura() {
        return estrutura;
    }
}

