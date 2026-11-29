
# Programação Concorrente em Java

## 1. Identificação

- **Instituição:** UTFPR — Campus Dois Vizinhos
- **Curso:** Engenharia de Software
- **Disciplina:** Programação Concorrente (PC17SW)
- **Professor:** Rodolfo Adamshuk Silva
- **Semestre:** 2026/2

## 2. Integrantes

- Ana Cristina Girelli
- Bruno de Souza Teles
- João Lucas M. Rickli
- Júlia Goulart Cunha
- Tais Carvalho

## 3. Tema

Programação Concorrente em Java com a biblioteca
java.util.concurrent — ExecutorService e BlockingQueue.

## 4. Objetivo

Demonstrar a utilização dos recursos de programação
concorrente da biblioteca java.util.concurrent por meio
da implementação do problema clássico do
produtor-consumidor.

O projeto utiliza ExecutorService para gerenciamento
das tarefas concorrentes e ArrayBlockingQueue para
sincronização e compartilhamento de dados entre
produtores e consumidores.

## 5. Tecnologias utilizadas

- Java 21 (LTS) — versão recomendada
- java.util.concurrent
- ExecutorService
- Executors
- BlockingQueue
- ArrayBlockingQueue
- Runnable
- Git e GitHub

Não são necessárias dependências externas.

## 6. Estrutura do projeto

```text
programacao-concorrente/
├── docs/
├── src/
│   ├── Main.java
│   ├── Buffer.java
│   ├── Produtor.java
│   └── Consumidor.java
├── testes/
├── .gitignore
└── README.md
```

## 7. Arquitetura

O sistema será composto por dois produtores e dois
consumidores, executados concorrentemente por um pool
de quatro threads.

Os produtores inserem elementos em um buffer
compartilhado de capacidade limitada.

Os consumidores retiram e processam os elementos
disponíveis no buffer.

A ArrayBlockingQueue será responsável pela
sincronização das operações sobre a fila.

Quando a fila estiver cheia, os produtores deverão
aguardar a disponibilidade de espaço.

Quando a fila estiver vazia, os consumidores deverão
aguardar a disponibilidade de elementos.

## 8. Configurações do exemplo

| Parâmetro | Valor |
|---|---|
| Produtores | 2 |
| Consumidores | 2 |
| Threads no pool | 4 |
| Capacidade do buffer | 5 |
| Itens por produtor | 10 |
| Total de itens | 20 |
| Sinal de encerramento | -1 |

## 9. Contratos das classes

### 9.1 Buffer.java

Responsável: Júlia Goulart Cunha.

Responsabilidades:

- Criar uma ArrayBlockingQueue de números inteiros.
- Gerenciar a capacidade da fila.
- Inserir elementos utilizando put().
- Retirar elementos utilizando take().
- Garantir a sincronização das operações.

Construtor e métodos obrigatórios:

```java
public Buffer(int capacidade)

public void inserir(int item)
    throws InterruptedException

public int retirar()
    throws InterruptedException
```

A classe não deverá utilizar sincronização manual
desnecessária, pois ArrayBlockingQueue já fornece
operações seguras para acesso concorrente.

### 9.2 Produtor.java

Responsável: Bruno de Souza Teles.

A classe deverá implementar Runnable.

Responsabilidades:

- Produzir a quantidade definida de elementos.
- Gerar identificadores positivos e distintos.
- Inserir os elementos no buffer compartilhado.
- Exibir informações sobre a produção.
- Tratar interrupções corretamente.

Construtor e método obrigatório:

```java
public Produtor(int id, Buffer buffer, int quantidade)

@Override
public void run()
```

### 9.3 Consumidor.java

Responsável: Bruno de Souza Teles.

A classe deverá implementar Runnable.

Responsabilidades:

- Retirar elementos do buffer compartilhado.
- Simular o processamento dos elementos.
- Exibir informações sobre o consumo.
- Identificar o sinal de encerramento (-1).
- Tratar interrupções corretamente.

Construtor e método obrigatório:

```java
public Consumidor(int id, Buffer buffer)

@Override
public void run()
```

### 9.4 Main.java

Responsável: João Lucas M. Rickli.

Responsabilidades:

- Instanciar o buffer compartilhado.
- Criar dois produtores e dois consumidores.
- Criar o ExecutorService com quatro threads.
- Submeter as quatro tarefas para execução.
- Aguardar a conclusão dos produtores com Future.get().
- Inserir um sinal de encerramento para cada consumidor.
- Encerrar o ExecutorService corretamente.
- Aguardar a finalização das tarefas.
- Tratar falhas, interrupções e limites de espera.

Método obrigatório:

```java
public static void main(String[] args)
```

## 10. Estratégia de encerramento

Será utilizado o padrão Poison Pill.

O valor -1 representará um sinal de encerramento
e não poderá ser utilizado como item de produção.

Fluxo de encerramento:

1. Os produtores concluem suas respectivas tarefas.
2. A classe Main confirma a conclusão dos produtores.
3. A classe Main insere dois sinais -1 no buffer.
4. Cada consumidor recebe um sinal e encerra sua tarefa.
5. O ExecutorService é encerrado.
6. A classe Main aguarda a conclusão da execução.

Em caso de falha ou interrupção, as tarefas deverão
ser canceladas e o executor encerrado adequadamente,
evitando bloqueios indefinidos.

## 11. Divisão das responsabilidades

| Integrante | Responsabilidade |
|---|---|
| Ana | Histórico, introdução e ambiente |
| João | ExecutorService e Main.java |
| Júlia | BlockingQueue e Buffer.java |
| Bruno | Produtor, Consumidor, arquitetura e integração |
| Tais | Testes, execução, resultados e conclusão |

Todos os integrantes são responsáveis pela pesquisa,
pelos slides e pelas referências de suas respectivas
partes.

## 12. Compilação e execução

Verificar a instalação do Java:

```bash
java -version
javac -version
```

Na pasta raiz do projeto, utilizando o terminal
do Windows:

```bash
javac -d out src/*.java
```

Executar:

```bash
java -cp out Main
```

Os comandos funcionarão após a implementação
e integração das classes.

## 13. Versionamento

Cada integrante deverá desenvolver sua implementação
em uma branch separada.

| Branch | Responsável |
|---|---|
| main | Versão integrada |
| feature/executor-service | João |
| feature/blocking-queue | Júlia |
| feature/produtor-consumidor | Bruno |
| feature/testes | Tais |
| docs/ambiente | Ana |

As alterações deverão ser integradas à branch main
após revisão e validação.

## 14. Testes previstos

- Produção e consumo dos 20 elementos.
- Ausência de perda ou duplicação de elementos.
- Bloqueio do produtor quando o buffer estiver cheio.
- Bloqueio do consumidor quando o buffer estiver vazio.
- Respeito à capacidade máxima do buffer.
- Encerramento correto dos consumidores.
- Encerramento correto do ExecutorService.
- Ausência de bloqueios indefinidos.

## 15. Referências iniciais

- Documentação oficial Java:
  https://docs.oracle.com/en/java/

- ExecutorService:
  https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html

- BlockingQueue:
  https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/BlockingQueue.html

- ArrayBlockingQueue:
  https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ArrayBlockingQueue.html

## 16. Status

Projeto em desenvolvimento para o seminário da
disciplina de Programação Concorrente.

Prazo de entrega: 04/12/2026.
