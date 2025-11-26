package estruturas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Implementação genérica de uma Lista Encadeada.
 * @param <T> Tipo dos elementos armazenados na lista
 */
public class ListaEncadeadaGenerica<T> {
    
    // Classe interna para representar um nó da lista
    private class No {
        T dado;
        No proximo;
        
        No(T dado) {
            this.dado = dado;
            this.proximo = null;
        }
    }
    
    private No inicio;  // Primeiro nó da lista
    private int tamanho; // Quantidade de elementos
    
    public ListaEncadeadaGenerica() {
        this.inicio = null;
        this.tamanho = 0;
    }
    
    /**
     * Adiciona um elemento ao final da lista.
     */
    public void adicionar(T elemento) {
        No novoNo = new No(elemento);
        
        if (inicio == null) {
            inicio = novoNo;
        } else {
            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
        tamanho++;
    }
    
    /**
     * Remove um elemento da lista, se existir.
     * @return true se removeu, false caso contrário
     */
    public boolean remover(T elemento) {
        if (inicio == null) {
            return false;
        }
        
        // Se está no início
        if (inicio.dado.equals(elemento)) {
            inicio = inicio.proximo;
            tamanho--;
            return true;
        }
        
        // Procura no resto da lista
        No atual = inicio;
        while (atual.proximo != null) {
            if (atual.proximo.dado.equals(elemento)) {
                atual.proximo = atual.proximo.proximo;
                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        
        return false;
    }
    
    public boolean estaVazia() {
        return inicio == null;
    }
    
    public int getTamanho() {
        return tamanho;
    }
    
    /**
     * Converte a lista encadeada para uma ArrayList.
     */
    public List<T> paraLista() {
        List<T> lista = new ArrayList<>();
        No atual = inicio;
        while (atual != null) {
            lista.add(atual.dado);
            atual = atual.proximo;
        }
        return lista;
    }
    
    /**
     * Filtra elementos da lista baseado em uma condição.
     * Retorna uma nova lista apenas com elementos que satisfazem a condição.
     */
    public ListaEncadeadaGenerica<T> filtrar(Predicate<T> condicao) {
        ListaEncadeadaGenerica<T> listaFiltrada = new ListaEncadeadaGenerica<>();
        No atual = inicio;
        
        // Percorre a lista e adiciona apenas os que passam no teste
        while (atual != null) {
            if (condicao.test(atual.dado)) {
                listaFiltrada.adicionar(atual.dado);
            }
            atual = atual.proximo;
        }
        
        return listaFiltrada;
    }
    
    /**
     * Mapeia elementos da lista transformando-os em outro tipo.
     * @param <R> Tipo do resultado da transformação
     */
    public <R> ListaEncadeadaGenerica<R> mapear(Function<T, R> funcao) {
        ListaEncadeadaGenerica<R> listaMapeada = new ListaEncadeadaGenerica<>();
        No atual = inicio;
        
        // Aplica a função de transformação em cada elemento
        while (atual != null) {
            listaMapeada.adicionar(funcao.apply(atual.dado));
            atual = atual.proximo;
        }
        
        return listaMapeada;
    }
    
    /**
     * Encontra o elemento máximo da lista usando o comparador fornecido.
     */
    public T max(Comparator<T> comparador) {
        if (inicio == null) {
            return null;
        }
        
        T maximo = inicio.dado;
        No atual = inicio.proximo;
        
        // Compara cada elemento com o máximo atual
        while (atual != null) {
            if (comparador.compare(atual.dado, maximo) > 0) {
                maximo = atual.dado;
            }
            atual = atual.proximo;
        }
        
        return maximo;
    }
    
    /**
     * Encontra o elemento mínimo da lista usando o comparador fornecido.
     */
    public T min(Comparator<T> comparador) {
        if (inicio == null) {
            return null;
        }
        
        T minimo = inicio.dado;
        No atual = inicio.proximo;
        
        // Compara cada elemento com o mínimo atual
        while (atual != null) {
            if (comparador.compare(atual.dado, minimo) < 0) {
                minimo = atual.dado;
            }
            atual = atual.proximo;
        }
        
        return minimo;
    }
    
    /**
     * Conta quantos elementos satisfazem a condição.
     */
    public int contar(Predicate<T> condicao) {
        int contador = 0;
        No atual = inicio;
        
        while (atual != null) {
            if (condicao.test(atual.dado)) {
                contador++;
            }
            atual = atual.proximo;
        }
        
        return contador;
    }
    
    /**
     * Executa uma ação para cada elemento da lista.
     */
    public void paraCada(java.util.function.Consumer<T> acao) {
        No atual = inicio;
        while (atual != null) {
            acao.accept(atual.dado);
            atual = atual.proximo;
        }
    }
    
    @Override
    public String toString() {
        if (inicio == null) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder("[");
        No atual = inicio;
        
        while (atual != null) {
            sb.append(atual.dado);
            if (atual.proximo != null) {
                sb.append(", ");
            }
            atual = atual.proximo;
        }
        
        sb.append("]");
        return sb.toString();
    }
}



