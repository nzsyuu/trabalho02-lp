import estruturas.ListaEncadeadaGenerica;
import exceptions.MinhaExcecao;
import operacoes.OperacoesNumericas;
import processador.ProcessadorEventos;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Classe principal do sistema de processamento de eventos numéricos.
 * Gerencia o menu interativo e a leitura de arquivos.
 */
public class GerenciadorEventos {
    
    private static ListaEncadeadaGenerica<Integer> listaEventos;
    private static Scanner scanner;
    private static boolean arquivoCarregado = false;
    
    public static void main(String[] args) {
        listaEventos = new ListaEncadeadaGenerica<>();
        scanner = new Scanner(System.in);
        
        exibirBoasVindas();
        
        // Loop principal do menu
        boolean continuar = true;
        while (continuar) {
            exibirMenu();
            continuar = processarOpcao();
        }
        
        scanner.close();
        System.out.println("\nPrograma encerrado. Até logo!");
    }
    
    private static void exibirBoasVindas() {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE GERENCIAMENTO DE EVENTOS NUMÉRICOS        ║");
        System.out.println("║   Trabalho de Linguagem de Programação II              ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
    }
    
    private static void exibirMenu() {
        System.out.println("\n┌─────────────── MENU PRINCIPAL ───────────────┐");
        System.out.println("│ 1. Carregar arquivo de dados                 │");
        System.out.println("│ 2. Exibir estrutura de dados                 │");
        System.out.println("│ 3. Processar operações (Reflexão)            │");
        System.out.println("│ 4. Aplicar métodos genéricos                 │");
        System.out.println("│ 5. Estatísticas                              │");
        System.out.println("│ 0. Sair                                      │");
        System.out.println("└──────────────────────────────────────────────┘");
        System.out.print("Escolha uma opção: ");
    }
    
    private static boolean processarOpcao() {
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    carregarArquivo();
                    break;
                case 2:
                    exibirEstrutura();
                    break;
                case 3:
                    processarOperacoes();
                    break;
                case 4:
                    aplicarMetodosGenericos();
                    break;
                case 5:
                    exibirEstatisticas();
                    break;
                case 0:
                    return false;
                default:
                    System.out.println("ERRO: Opção inválida! Tente novamente.");
            }
        } catch (Exception e) {
            System.out.println("ERRO: entrada inválida. Por favor, digite um número.");
            scanner.nextLine();
        }
        
        return true;
    }
    
    /**
     * Carrega dados de um arquivo texto e insere na lista encadeada.
     * Trata exceções de arquivo não encontrado, formato inválido e regras de negócio.
     */
    private static void carregarArquivo() {
        System.out.print("\nDigite o caminho do arquivo (ou pressione ENTER para 'dados.txt'): ");
        String caminhoArquivo = scanner.nextLine().trim();
        
        // Se não digitou nada, usa o arquivo padrão
        if (caminhoArquivo.isEmpty()) {
            caminhoArquivo = "dados.txt";
        }
        
        System.out.println("\nCarregando arquivo: " + caminhoArquivo);
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        // Limpa a lista antes de carregar novos dados
        listaEventos = new ListaEncadeadaGenerica<>();
        
        BufferedReader reader = null;
        int linhaAtual = 0;
        int inseridos = 0;
        int ignorados = 0;
        
        try {
            reader = new BufferedReader(new FileReader(caminhoArquivo));
            String linha;
            
            // Lê linha por linha do arquivo
            while ((linha = reader.readLine()) != null) {
                linhaAtual++;
                linha = linha.trim(); // Remove espaços em branco
                
                // Pula linhas vazias
                if (linha.isEmpty()) {
                    System.out.println("Linha " + linhaAtual + ": [vazia] - ignorada");
                    ignorados++;
                    continue;
                }
                
                try {
                    // Tenta converter para inteiro
                    int numero = Integer.parseInt(linha);
                    
                    // Valida se o número é positivo (regra de negócio)
                    try {
                        MinhaExcecao.validarNumero(numero);
                        listaEventos.adicionar(numero);
                        System.out.println("Linha " + linhaAtual + ": " + numero + " [OK] inserido");
                        inseridos++;
                        
                    } catch (MinhaExcecao e) {
                        // Número negativo ou zero - viola regra de negócio
                        System.out.println("Linha " + linhaAtual + ": " + numero + " [ERRO] " + e.getMessage());
                        ignorados++;
                    }
                    
                } catch (NumberFormatException e) {
                    // Não conseguiu converter para inteiro
                    System.out.println("Linha " + linhaAtual + ": '" + linha + "' [ERRO] Erro: formato inválido. Use apenas inteiros.");
                    ignorados++;
                }
            }
            
            arquivoCarregado = true;
            
        } catch (FileNotFoundException e) {
            // Arquivo não existe
            System.out.println("\nERRO: arquivo não encontrado.");
            System.out.println("   Verifique se o caminho está correto: " + caminhoArquivo);
            arquivoCarregado = false;
            
        } catch (IOException e) {
            // Erro de leitura
            System.out.println("\nERRO: erro ao ler o arquivo: " + e.getMessage());
            arquivoCarregado = false;
            
        } finally {
            // Sempre fecha o arquivo, mesmo se der erro
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("[AVISO] Erro ao fechar arquivo.");
                }
            }
        }
        
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        if (arquivoCarregado) {
            System.out.println("[OK] Arquivo processado com sucesso!");
            System.out.println("   • Elementos inseridos: " + inseridos);
            System.out.println("   • Elementos ignorados: " + ignorados);
            System.out.println("   • Total de linhas: " + linhaAtual);
        }
    }
    
    /**
     * Exibe o conteúdo atual da lista encadeada.
     */
    private static void exibirEstrutura() {
        if (!arquivoCarregado || listaEventos.estaVazia()) {
            System.out.println("\n[AVISO] A estrutura está vazia. Carregue um arquivo primeiro.");
            return;
        }
        
        System.out.println("\nESTRUTURA DE DADOS (Lista Encadeada)");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("Tamanho: " + listaEventos.getTamanho() + " elemento(s)");
        System.out.println("Conteúdo: " + listaEventos);
    }
    
    /**
     * Processa os elementos usando reflexão para descobrir e executar métodos @Acao.
     */
    private static void processarOperacoes() {
        if (!arquivoCarregado || listaEventos.estaVazia()) {
            System.out.println("\n[AVISO] A estrutura está vazia. Carregue um arquivo primeiro.");
            return;
        }
        
        System.out.println("\nPROCESSAMENTO COM REFLEXÃO");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        try {
            OperacoesNumericas operacoes = new OperacoesNumericas();
            ProcessadorEventos<Integer> processador = new ProcessadorEventos<>(listaEventos);
            processador.processar(operacoes);
            
            System.out.println("\nTotal de operações executadas: " + operacoes.getTotalProcessado());
            
        } catch (Exception e) {
            System.out.println("ERRO: erro durante o processamento: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void aplicarMetodosGenericos() {
        if (!arquivoCarregado || listaEventos.estaVazia()) {
            System.out.println("\n[AVISO] A estrutura está vazia. Carregue um arquivo primeiro.");
            return;
        }
        
        System.out.println("\nMÉTODOS GENÉRICOS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        System.out.println("\n1. Filtrar números pares:");
        ListaEncadeadaGenerica<Integer> pares = listaEventos.filtrar(numero -> numero % 2 == 0);
        System.out.println("   Resultado: " + pares);
        
        System.out.println("\n2. Filtrar números maiores que 20:");
        ListaEncadeadaGenerica<Integer> maioresQue20 = listaEventos.filtrar(numero -> numero > 20);
        System.out.println("   Resultado: " + maioresQue20);
        
        System.out.println("\n3. Mapear para o dobro:");
        ListaEncadeadaGenerica<Integer> dobrados = listaEventos.mapear(numero -> numero * 2);
        System.out.println("   Original: " + listaEventos);
        System.out.println("   Dobrados: " + dobrados);
        
        System.out.println("\n4. Mapear para String:");
        ListaEncadeadaGenerica<String> strings = listaEventos.mapear(numero -> "Número: " + numero);
        System.out.println("   Resultado: " + strings);
        
        System.out.println("\n5. Encontrar máximo e mínimo:");
        Integer maximo = listaEventos.max(Comparator.naturalOrder());
        Integer minimo = listaEventos.min(Comparator.naturalOrder());
        System.out.println("   Máximo: " + maximo);
        System.out.println("   Mínimo: " + minimo);
        
        System.out.println("\n6. Contar números ímpares:");
        int impares = listaEventos.contar(numero -> numero % 2 != 0);
        System.out.println("   Total de ímpares: " + impares);
    }
    
    private static void exibirEstatisticas() {
        if (!arquivoCarregado || listaEventos.estaVazia()) {
            System.out.println("\n[AVISO] A estrutura está vazia. Carregue um arquivo primeiro.");
            return;
        }
        
        System.out.println("\nESTATÍSTICAS");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        int total = listaEventos.getTamanho();
        int pares = listaEventos.contar(numero -> numero % 2 == 0);
        int impares = listaEventos.contar(numero -> numero % 2 != 0);
        Integer maximo = listaEventos.max(Comparator.naturalOrder());
        Integer minimo = listaEventos.min(Comparator.naturalOrder());
        
        // Calcula a média dos valores
        final double[] soma = {0};
        listaEventos.paraCada(numero -> soma[0] += numero);
        double media = soma[0] / total;
        
        System.out.println("Total de elementos: " + total);
        System.out.println("Números pares: " + pares + " (" + String.format("%.1f", pares * 100.0 / total) + "%)");
        System.out.println("Números ímpares: " + impares + " (" + String.format("%.1f", impares * 100.0 / total) + "%)");
        System.out.println("Valor máximo: " + maximo);
        System.out.println("Valor mínimo: " + minimo);
        System.out.println("Média: " + String.format("%.2f", media));
        System.out.println("Amplitude: " + (maximo - minimo));
    }
}

