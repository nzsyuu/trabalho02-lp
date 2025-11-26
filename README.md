# Sistema de Gerenciamento de Eventos Numéricos

Trabalho de **Linguagem de Programação II** - Implementação de estruturas de dados, reflexão, generics e tratamento de exceções em Java.

## Descrição

Sistema que lê números de um arquivo, armazena em uma estrutura de dados genérica (Lista Encadeada) e processa automaticamente os dados usando reflexão para descobrir e executar métodos anotados.

## Funcionalidades

### Requisitos Implementados

1. **Tratamento de Exceções**
   - Arquivo inexistente (`FileNotFoundException`)
   - Dados inválidos (`NumberFormatException`)
   - Regra de negócio - `MinhaExcecao` para números ≤ 0
   - Uso correto de `try-catch-finally`

2. **Generics**
   - Lista Encadeada Genérica (`ListaEncadeadaGenerica<T>`)
   - Processador Genérico (`ProcessadorEventos<T>`)
   - Métodos genéricos extras:
     - `filtrar(Predicate<T>)` - filtra elementos
     - `mapear(Function<T, R>)` - transforma elementos
     - `max(Comparator<T>)` - encontra máximo
     - `min(Comparator<T>)` - encontra mínimo
     - `contar(Predicate<T>)` - conta elementos com condição

3. **Anotações + Reflexão**
   - `@Processar` - marca classes com operações
   - `@Acao` - marca métodos a serem descobertos
   - Reflexão para descobrir e executar métodos
   - Tratamento de `InvocationTargetException`, `IllegalAccessException`

4. **Estruturas de Dados**
   - Lista Encadeada implementada do zero
   - Inserção e percurso corretos
   - Métodos auxiliares (adicionar, remover, paraCada)

5. **Boas Práticas**
   - Código organizado em pacotes
   - Métodos coesos e bem documentados
   - Nomes de variáveis claros
   - Comentários Javadoc
   - Tratamento robusto de erros

## Estrutura do Projeto

```
trabalho02-lp/
├── src/
│   ├── annotations/
│   │   ├── Processar.java       # Anotação de classe
│   │   └── Acao.java             # Anotação de método
│   ├── exceptions/
│   │   └── MinhaExcecao.java     # Exceção customizada
│   ├── estruturas/
│   │   └── ListaEncadeadaGenerica.java  # Estrutura genérica
│   ├── processador/
│   │   └── ProcessadorEventos.java      # Reflexão
│   ├── operacoes/
│   │   └── OperacoesNumericas.java      # Operações anotadas
│   └── GerenciadorEventos.java   # Classe principal (Main)
├── dados.txt                      # Arquivo de entrada
└── README.md                      # Este arquivo
```

## Como Executar

### Compilar

```bash
cd trabalho02-lp
javac -d bin src/**/*.java src/*.java
```

### Executar

```bash
java -cp bin GerenciadorEventos
```

## Formato do Arquivo de Entrada

O arquivo `dados.txt` deve conter um número por linha:

```
10
25
-4      # Será rejeitado (negativo)
abc     # Será rejeitado (inválido)
7
0       # Será rejeitado (zero)
42
```

## Menu Interativo

```
┌─────────────── MENU PRINCIPAL ───────────────┐
│ 1. Carregar arquivo de dados                 │
│ 2. Exibir estrutura de dados                 │
│ 3. Processar operações (Reflexão)            │
│ 4. Aplicar métodos genéricos                 │
│ 5. Estatísticas                              │
│ 0. Sair                                      │
└──────────────────────────────────────────────┘
```

### Opção 1 - Carregar Arquivo
- Lê arquivo linha por linha
- Trata exceções: arquivo não encontrado, formato inválido, regra de negócio
- Mostra feedback detalhado de cada linha

### Opção 2 - Exibir Estrutura
- Mostra conteúdo da lista encadeada
- Exibe tamanho e elementos

### Opção 3 - Processar Operações
- Usa **reflexão** para descobrir métodos `@Acao`
- Executa automaticamente:
  - `dobrar()` - multiplica por 2
  - `imprimir()` - exibe valor
  - `incrementar()` - adiciona 1
  - `quadrado()` - eleva ao quadrado
  - `ehPar()` - verifica paridade

### Opção 4 - Métodos Genéricos
Demonstra uso de **Generics** com:
- Filtrar pares
- Filtrar > 20
- Mapear para dobro
- Mapear para String
- Max/Min
- Contar ímpares

### Opção 5 - Estatísticas
- Total de elementos
- Quantidade de pares/ímpares
- Máximo, mínimo, média, amplitude

## Exemplos de Tratamento de Exceções

### Arquivo Inexistente
```
ERRO: arquivo não encontrado.
   Verifique se o caminho está correto: arquivo_inexistente.txt
```

### Formato Inválido
```
Linha 4: 'abc' [ERRO] Erro: formato inválido. Use apenas inteiros.
```

### Regra de Negócio
```
Linha 3: -4 [ERRO] Erro: número não permitido pela regra de negócio.
```

## Detalhes Técnicos

### Generics
- `ListaEncadeadaGenerica<T>` - estrutura genérica
- `ProcessadorEventos<T>` - processador genérico
- Métodos com `Predicate<T>`, `Function<T, R>`, `Comparator<T>`

### Reflexão
```java
// Descobre métodos anotados
for (Method metodo : classe.getDeclaredMethods()) {
    if (metodo.isAnnotationPresent(Acao.class)) {
        metodo.setAccessible(true);
        metodo.invoke(instancia, parametro);
    }
}
```

### Tratamento de Exceções
- `try-catch-finally` para leitura de arquivo
- `FileNotFoundException` - arquivo não existe
- `NumberFormatException` - formato inválido
- `MinhaExcecao` - regra de negócio
- `InvocationTargetException` - erro em reflexão




