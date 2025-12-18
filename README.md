# 8-Puzzle - Resolução de problema de Inteligência Artificial e Computacional

Este projeto implementa duas estratégias de busca para resolver o clássico problema do 8-puzzle:

- **Busca em Largura**
- **Busca pela Melhor Escolha**

O sistema aceita strings de entrada representando o estado inicial do tabuleiro, valida os dados e retorna o caminho da solução (caso exista), o tempo de execução e o custo da solução.

---

## 🧩 Sobre o 8-Puzzle

O 8-puzzle é um quebra-cabeça deslizante composto por um tabuleiro 3x3 com 8 peças numeradas de 1 a 8 e um espaço vazio (representado por 0). O objetivo é reorganizar as peças até atingir o estado final:

```
                                          1 2 3
[1, 2, 3, 4, 0, 5, 6, 7, 8]    ou seja    4 0 5
                                          6 7 8
````

---

## 📁 Estrutura do Projeto

- `Main.java`: Classe principal. Executa os testes com diferentes estados iniciais do puzzle e exibe os resultados das buscas.
- `BuscaEmLargura.java`: Implementa a estratégia de busca em largura (sem heurística).
- `BuscaPelaMelhorEscolha.java`: Implementa a estratégia de busca pela melhor escolha, utilizando a distância de Manhattan como heurística.
- `EstadoPuzzle.java`: Representa um estado do puzzle. Responsável por validar a entrada, gerar estados filhos e verificar se o objetivo foi alcançado.
- `Resposta.java`: Representa a resposta de uma execução de busca, contendo o resultado (sucesso ou falha), tempo de execução, custo da solução, quantidade de estados gerados e uma mensagem de erro (se houver).
- `RespostaDetalhada.java`: Wrapper contendo uma resposta e informações extras como o nome do algoritmo e a entrada analisada. Usado para análise comparativa.
- `RespostaUtil.java`: Classe utilitária responsável por imprimir uma tabela formatada no console com os resultados de execuções de algoritmos de resolução de problemas.
- `Resultado.java`: Representa a o resultado de uma tentativa de resolução do puzzle. Pode indicar se a resolução foi bem-sucedida ou se houve falha.
- `MensagemErro.java`: Enum com mensagens de erro utilizadas na validação de entrada.
- `MensagemLog.java`: Enum para mensagens de log durante a execução (opcional, se incluído).
  
---

## 🚀 Execução

1. **Pré-requisitos:**
    - Java 21 instalado;
    - Editor ou IDE (ex: IntelliJ, Eclipse, VS Code com extensão Java).

2. **Passo a passo:**
    - Clone ou baixe o projeto localmente;
    - Abra o projeto em sua IDE preferida;
    - Compile todos os arquivos Java, se necessário;
    - Execute a classe `Main`;
    - Observe os logs de execução no console.

A aplicação irá rodar as duas buscas para cada estado definido no array `entradas` da classe `Main`.

---

## ✅ Regras de Validação

* A string deve conter exatamente **9 caracteres**.
* Todos os caracteres devem ser **dígitos numéricos** entre 0 e 8.
* Os dígitos devem ser **únicos** (não repetidos).
* O estado deve ser **solucionável** (baseado na paridade das inversões).

Erros de entrada são reportados claramente com mensagens amigáveis.

---

## 🔍 Exemplo de Entrada e Saída

### Entrada

```java
String entrada = "123045678";
```

### Saída

```
Entrada: 123045678 | Horário: 11:04:10
Execução da Busca em Largura iniciada!
------------------------------
Resultado: SUCESSO
Duração: 0 milissegundos
Custo: 1 níveis
Estados gerados: 3
Caminho até o objetivo:
[1, 2, 3, 0, 4, 5, 6, 7, 8]
[1, 2, 3, 4, 0, 5, 6, 7, 8]
------------------------------
Execução da Busca pela Melhor Escolha iniciada!
------------------------------
Resultado: SUCESSO
Duração: 0 milissegundos
Custo: 1 níveis
Estados gerados: 3
Caminho até o objetivo:
[1, 2, 3, 0, 4, 5, 6, 7, 8]
[1, 2, 3, 4, 0, 5, 6, 7, 8]
------------------------------
```

---

## 📊 Análise de Resultados com Tabela de Desempenho

O projeto inclui uma funcionalidade que imprime no console uma tabela comparando os resultados dos algoritmos de forma clara e ajustável:

```
+------------+--------------------------+----------------+---------+--------+-----------------+--------------+
| Entrada    | Algoritmo                | Resultado      | Duração | Custo  | Estados Gerados | Erro         |
+------------+--------------------------+----------------+---------+--------+-----------------+--------------+
| 462137085  | Busca em Largura         | SUCESSO        | 92ms    | 12     | 1378            | -            |
| 462137085  | Busca pela Melhor Escolha| SUCESSO        | 14ms    | 12     | 402             | -            |
...
```

Essa análise é útil para comparar o desempenho dos algoritmos em diferentes cenários de entrada.
