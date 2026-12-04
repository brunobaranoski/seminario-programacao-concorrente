# Programação Concorrente em Java

## 1. Identificação

- **Instituição:** Universidade Tecnológica Federal do Paraná (UTFPR) — Campus Dois Vizinhos
- **Curso:** Engenharia de Software
- **Disciplina:** Programação Concorrente (PC17SW)
- **Professor:** Prof. Dr. Rodolfo Adamshuk Silva
- **Semestre:** 2026/2
- **Status:** Concluído

## 2. Integrantes

Integrantes na ordem de apresentação:

1. Ana Cristina Girelli
2. João Lucas M. Rickli
3. Júlia Goulart Cunha
4. Bruno de Souza Teles
5. Tais Carvalho

## 3. Tema

Programação Concorrente em Java com a biblioteca
`java.util.concurrent` — ExecutorService e BlockingQueue.

## 4. Objetivo

Demonstrar a utilização dos recursos de programação concorrente
da biblioteca `java.util.concurrent` por meio da implementação
do problema clássico do produtor-consumidor.

O projeto utiliza `ExecutorService` para o gerenciamento das
tarefas concorrentes e `ArrayBlockingQueue` para a sincronização
das operações e a comunicação entre produtores e consumidores
por meio de um buffer compartilhado.

A implementação permite demonstrar conceitos como:

- Concorrência e paralelismo;
- Memória compartilhada;
- Sincronização;
- Exclusão mútua;
- Operações bloqueantes;
- Gerenciamento de threads;
- Encerramento coordenado de tarefas.

## 5. Tecnologias utilizadas

- Java 21 (LTS);
- Eclipse Temurin JDK;
- java.util.concurrent;
- ExecutorService;
- Executors;
- BlockingQueue;
- ArrayBlockingQueue;
- Future;
- TimeUnit;
- Runnable;
- Git e GitHub.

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

| Arquivo | Descrição |
|---|---|
| Main.java | Integração e gerenciamento das tarefas concorrentes |
| Buffer.java | Encapsulamento da fila compartilhada |
| Produtor.java | Geração e inserção de elementos |
| Consumidor.java | Retirada e processamento de elementos |
| docs/ | Documentação complementar |
| testes/ | Arquivos relacionados à validação do projeto |

## 7. Arquitetura da solução

O sistema é composto por dois produtores e dois consumidores,
executados concorrentemente por um pool de quatro threads,
gerenciado pelo `ExecutorService`.

Todos os produtores e consumidores compartilham uma única
instância da classe `Buffer`, que encapsula uma
`ArrayBlockingQueue<Integer>` com capacidade limitada.

Os produtores inserem elementos no buffer compartilhado,
enquanto os consumidores retiram e processam os elementos
disponíveis.

A `ArrayBlockingQueue` fornece internamente os mecanismos
necessários para a sincronização das operações sobre a fila.

- Quando a fila está cheia, a operação `put()` bloqueia
  o produtor até que exista espaço disponível.
- Quando a fila está vazia, a operação `take()` bloqueia
  o consumidor até que exista um elemento disponível.

Dessa forma, não é necessário implementar manualmente
mecanismos de exclusão mútua ou utilizar espera ocupada
para controlar essas operações.

As tarefas podem executar concorrentemente e, dependendo
dos recursos de hardware e do escalonamento realizado
pelo sistema operacional, também podem executar em paralelo.

## 8. Configurações do exemplo

| Parâmetro | Valor |
|---|---|
| Produtores | 2 |
| Consumidores | 2 |
| Threads no pool | 4 |
| Capacidade do buffer | 5 |
| Itens por produtor | 10 |
| Total de itens produzidos | 20 |
| Intervalo de produção | 200 ms |
| Intervalo de consumo | 500 ms |
| Sinal de encerramento | -1 |
| Sinais de encerramento | 2 |
| Limite de espera por chamada Future.get() | 30 segundos |
| Limite de espera em awaitTermination() | 5 segundos |

O primeiro produtor gera os elementos de 1 a 10,
enquanto o segundo gera os elementos de 11 a 20.

O intervalo de consumo é propositalmente maior que o
intervalo de produção, favorecendo situações em que o
buffer atinge sua capacidade máxima.

## 9. Implementação das classes

### 9.1 Buffer.java

Responsável por encapsular a estrutura de dados compartilhada
entre produtores e consumidores.

Principais responsabilidades:

- Instanciar uma ArrayBlockingQueue de números inteiros;
- Definir a capacidade máxima da fila;
- Inserir elementos utilizando put();
- Retirar elementos utilizando take();
- Disponibilizar operações seguras para acesso concorrente.

Construtor e métodos:

```java
public Buffer(int capacidade)

public void inserir(int item)
    throws InterruptedException

public int retirar()
    throws InterruptedException
```

A classe utiliza os mecanismos internos de sincronização
da ArrayBlockingQueue, dispensando a implementação manual
de locks ou semáforos para as operações sobre a fila.

### 9.2 Produtor.java

Implementa a interface `Runnable` e representa uma tarefa
responsável pela geração de elementos.

Principais responsabilidades:

- Produzir a quantidade definida de elementos;
- Gerar valores positivos e distintos;
- Inserir elementos no buffer compartilhado;
- Registrar a produção no terminal;
- Simular o intervalo de produção;
- Tratar interrupções durante a execução.

Construtor e método:

```java
public Produtor(int id, Buffer buffer, int quantidade)

@Override
public void run()
```

A geração dos elementos utiliza a expressão:

```java
int item = (id - 1) * quantidade + i;
```

Essa expressão permite que, na configuração adotada,
cada produtor gere um conjunto distinto de valores,
facilitando a validação dos resultados.

### 9.3 Consumidor.java

Implementa a interface `Runnable` e representa uma tarefa
responsável pela retirada e pelo processamento de elementos.

Principais responsabilidades:

- Retirar elementos do buffer compartilhado;
- Registrar o consumo no terminal;
- Simular o processamento dos elementos;
- Identificar o sinal de encerramento (-1);
- Finalizar sua execução após receber esse sinal;
- Tratar interrupções durante a execução.

Construtor e método:

```java
public Consumidor(int id, Buffer buffer)

@Override
public void run()
```

Os consumidores executam dentro de um laço contínuo,
encerrado quando recebem o sinal especial de finalização.

### 9.4 Main.java

Representa o ponto de entrada da aplicação e é responsável
pela integração dos componentes e pelo gerenciamento
das tarefas concorrentes.

Principais responsabilidades:

- Instanciar o buffer compartilhado;
- Criar dois produtores e dois consumidores;
- Configurar o ExecutorService com quatro threads;
- Submeter as quatro tarefas para execução;
- Acompanhar a execução por meio de objetos Future;
- Aguardar a conclusão dos produtores;
- Inserir um sinal de encerramento para cada consumidor;
- Aguardar a conclusão dos consumidores;
- Encerrar o ExecutorService;
- Tratar interrupções, falhas e limites de espera.

Método principal:

```java
public static void main(String[] args)
```

## 10. Principais métodos utilizados

| Método | Finalidade |
|---|---|
| newFixedThreadPool(4) | Criar um pool fixo de quatro threads |
| submit() | Submeter uma tarefa e retornar um Future |
| put(item) | Inserir um elemento, aguardando espaço se necessário |
| take() | Retirar um elemento, aguardando sua disponibilidade |
| get(30, TimeUnit.SECONDS) | Aguardar a conclusão de uma tarefa com limite de tempo |
| Thread.sleep() | Simular intervalos de produção e consumo |
| Thread.currentThread().interrupt() | Restaurar o estado de interrupção da thread |
| shutdown() | Impedir novas submissões e permitir a conclusão das tarefas existentes |
| awaitTermination(5, TimeUnit.SECONDS) | Aguardar a finalização do executor por até cinco segundos |
| shutdownNow() | Tentar interromper tarefas em execução e impedir a execução das tarefas pendentes |

## 11. Estratégia de encerramento

A implementação utiliza o padrão **Poison Pill**, no qual
um valor especial representa um sinal de encerramento
para os consumidores.

O valor escolhido é `-1`, pois os elementos produzidos
são exclusivamente positivos.

### Fluxo de encerramento

1. Os produtores concluem suas respectivas tarefas.
2. A classe Main confirma a conclusão dos produtores
   utilizando Future.get().
3. A classe Main insere dois sinais -1 no buffer,
   um para cada consumidor.
4. Os consumidores processam os elementos restantes.
5. Cada consumidor recebe um sinal de encerramento
   e finaliza sua tarefa.
6. A classe Main aguarda a conclusão dos consumidores.
7. O ExecutorService é encerrado utilizando shutdown().
8. O método awaitTermination() aguarda a finalização
   do executor.

A ArrayBlockingQueue segue a organização FIFO
(First In, First Out), garantindo que os sinais de
encerramento sejam retirados após os elementos normais
que ainda estavam na fila quando os sinais foram inseridos.

### Tratamento de falhas

A implementação possui tratamento para interrupções,
falhas de execução e limites de espera.

Em situações excepcionais, o método shutdownNow()
é utilizado para tentar interromper as tarefas em execução.

Entretanto, as inserções bloqueantes dos sinais de encerramento
ainda podem permanecer bloqueadas em determinados cenários
de falha dos consumidores. Essa situação é reconhecida
como uma limitação da implementação atual.

## 12. Compilação e execução

### Pré-requisitos

- Java Development Kit (JDK) 21;
- Terminal com acesso aos comandos java e javac;
- Código-fonte do projeto.

Não é necessário instalar bibliotecas externas.

### Verificação do ambiente

```bash
java -version
javac -version
```

### Compilação

Na pasta raiz do projeto, execute:

```bash
javac -d out src/*.java
```

### Execução

```bash
java -cp out Main
```

### Comportamento esperado

Durante a execução, o terminal apresenta registros das
atividades realizadas pelos produtores e consumidores.

Exemplo ilustrativo:

```text
Produtor 1 produziu: 1
Produtor 2 produziu: 11
Consumidor 1 consumiu: 1
Consumidor 2 consumiu: 11
```

A ordem das mensagens pode variar entre execuções devido
ao escalonamento e à natureza concorrente das tarefas.

## 13. Testes realizados

A implementação foi avaliada considerando três cenários:

### 13.1 Execução normal

Foram realizadas três execuções independentes da aplicação
com a configuração padrão:

- Dois produtores;
- Dois consumidores;
- Dez elementos por produtor;
- Buffer com capacidade para cinco elementos.

Os valores produzidos e consumidos foram comparados
para verificar possíveis perdas ou duplicações.

### 13.2 Buffer cheio

Foi utilizado um buffer com capacidade para dois elementos,
preenchido antes de uma tentativa de inserção adicional.

O teste demonstrou que a operação put() aguarda até que
um espaço seja disponibilizado na fila.

### 13.3 Buffer vazio

Foi realizada uma tentativa de retirada em um buffer
inicialmente vazio.

O teste demonstrou que a operação take() aguarda até
que um elemento seja inserido na fila.

## 14. Resultados

### Execuções normais

| Execução | Produzidos | Consumidos | Correspondência |
|---|---:|---:|---|
| 1 | 20 | 20 | Sim |
| 2 | 20 | 20 | Sim |
| 3 | 20 | 20 | Sim |
| **Total** | **60** | **60** | **3/3** |

Nas três execuções realizadas, os valores produzidos
corresponderam aos valores consumidos.

Não foram identificadas perdas ou duplicações de
elementos nas execuções avaliadas.

### Testes de bloqueio

| Cenário | Resultado observado |
|---|---|
| Buffer cheio | O produtor aguardou a disponibilidade de espaço |
| Buffer vazio | O consumidor aguardou a disponibilidade de elementos |
| Execução normal | Produção e consumo dos 20 elementos |

Os resultados demonstraram o comportamento esperado
dos mecanismos de sincronização utilizados, considerando
os cenários avaliados.

## 15. Vantagens e limitações

### Vantagens

- Simplificação do gerenciamento de threads;
- Separação das responsabilidades entre as classes;
- Sincronização fornecida pela própria biblioteca Java;
- Ausência de espera ocupada nas operações put() e take();
- Controle da capacidade do buffer;
- Comunicação segura entre produtores e consumidores;
- Encerramento coordenado das tarefas no fluxo normal.

### Limitações

- Quantidade de produtores, consumidores e threads
  definida diretamente no código;
- Capacidade do buffer definida na implementação;
- Reserva do valor -1 para sinalizar o encerramento;
- Possibilidade de bloqueio na inserção dos sinais
  de encerramento em determinados cenários de falha;
- Testes restritos aos cenários avaliados, sem cobertura
  de todas as possíveis situações de concorrência.

### Possíveis melhorias

- Permitir a configuração dinâmica dos parâmetros;
- Utilizar operações de inserção com limite de tempo;
- Aprimorar o tratamento de falhas dos consumidores;
- Automatizar testes adicionais de concorrência;
- Avaliar diferentes configurações de capacidade do buffer
  e quantidade de threads.

## 16. Divisão das responsabilidades

| Integrante | Responsabilidade |
|---|---|
| Ana Cristina Girelli | Introdução, histórico, evolução e configuração do ambiente |
| João Lucas M. Rickli | ExecutorService, gerenciamento de tarefas e Main.java |
| Júlia Goulart Cunha | BlockingQueue, sincronização e Buffer.java |
| Bruno de Souza Teles | Problema, arquitetura, produtores, consumidores, integração e encerramento |
| Tais Carvalho | Testes, execução, análise dos resultados e conclusão |

## 17. Versionamento

O projeto utiliza Git e GitHub para controle de versão
e organização das atividades.

| Branch | Finalidade |
|---|---|
| main | Versão integrada do projeto |
| feature/executor-service | Gerenciamento das tarefas concorrentes |
| feature/blocking-queue | Implementação do buffer compartilhado |
| feature/produtor-consumidor | Implementação dos produtores e consumidores |
| feature/testes | Testes e validação |
| docs/ambiente | Documentação do ambiente |

Repositório:

https://github.com/brunobaranoski/seminario-programacao-concorrente

## 18. Apresentação do seminário

A apresentação aborda os fundamentos teóricos da biblioteca
java.util.concurrent, a implementação do problema do
produtor-consumidor e a demonstração dos resultados obtidos
durante os testes.

**Link do vídeo:** [INSERIR LINK DO VÍDEO]

## 19. Conclusão

O desenvolvimento do projeto permitiu demonstrar a utilização
dos recursos da biblioteca java.util.concurrent na resolução
do problema clássico do produtor-consumidor.

O ExecutorService possibilitou o gerenciamento das tarefas
concorrentes, enquanto a ArrayBlockingQueue forneceu os
mecanismos necessários para sincronizar as operações sobre
o buffer compartilhado.

Nos cenários avaliados, os elementos produzidos foram
consumidos corretamente, e as operações bloqueantes
apresentaram o comportamento esperado nas situações
de fila cheia e fila vazia.

A implementação demonstra como as abstrações disponibilizadas
pela biblioteca Java podem simplificar o desenvolvimento de
aplicações concorrentes, reduzindo a necessidade de gerenciar
manualmente threads e mecanismos de sincronização.

## 20. Referências

- SILVA, Rodolfo Adamshuk. **Material didático para a disciplina
  de Programação Concorrente.** 1. ed., versão 1.0, 2026. 106 p.

- ORACLE. **Java SE 21 — java.util.concurrent.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/package-summary.html).

- ORACLE. **Java SE 21 — ExecutorService.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html).

- ORACLE. **Java SE 21 — Executors.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Executors.html).

- ORACLE. **Java SE 21 — Future.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Future.html).

- ORACLE. **Java SE 21 — BlockingQueue.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/BlockingQueue.html).

- ORACLE. **Java SE 21 — ArrayBlockingQueue.**
  [Documentação oficial](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ArrayBlockingQueue.html).

- JAVA COMMUNITY PROCESS. **JSR 166 — Concurrency Utilities.**
  [Documentação](https://jcp.org/aboutJava/communityprocess/final/jsr166/index.html).

- ECLIPSE ADOPTIUM. **Eclipse Temurin JDK — Windows MSI Installer.**
  [Documentação de instalação](https://adoptium.net/installation/windows).

---

Projeto acadêmico desenvolvido para a disciplina de
Programação Concorrente (PC17SW).

**UTFPR — Campus Dois Vizinhos | Engenharia de Software | 2026/2**
