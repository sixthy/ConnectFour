# Jogo em 4 Linhas

Projeto desenvolvido em Java como trabalho (faculdade) prático de lógica de programação e estruturas básicas.

O projeto implementa um jogo de **4 em linha**, também conhecido como **Connect Four**, jogado por dois jogadores no terminal. O objetivo é alinhar quatro peças do mesmo jogador na horizontal, vertical ou diagonal.

---

## Tecnologias utilizadas

- Java
- Java 21
- Eclipse IDE
- Programação orientada a objetos
- Manipulação de arquivos
- Javadoc
- Terminal/Console

---

## Funcionalidades

- Menu principal interativo
- Modo de jogo para dois jogadores
- Tabuleiro 6x7
- Inserção de peças por coluna
- Validação de colunas disponíveis
- Validação de coluna cheia
- Alternância automática entre jogador 1 e jogador 2
- Verificação de vitória na horizontal
- Verificação de vitória na vertical
- Verificação de vitória nas diagonais
- Detecção de empate
- Opção de jogar novamente
- Registro dos resultados em arquivo `.txt`
- Leaderboard com histórico de partidas
- Geração de documentação com Javadoc

---

## Estrutura principal do projeto

```txt
JogoEm4Linhas/
├── src/
│   ├── module-info.java
│   └── jogo/
│       └── Main.java
│
├── bin/
│   ├── module-info.class
│   └── jogo/
│       └── Main.class
│
├── doc/
│   ├── index.html
│   ├── allclasses-index.html
│   ├── allpackages-index.html
│   └── JogoEm4Linhas/
│
├── resultados_connect4.txt
├── .classpath
├── .project
└── .settings/
```

---

## Objetivo do projeto

O objetivo deste projeto foi desenvolver um jogo funcional em Java, praticando conceitos importantes como:

- Entrada de dados pelo utilizador
- Estruturas condicionais
- Ciclos de repetição
- Matrizes
- Métodos estáticos
- Validação de dados
- Escrita e leitura de ficheiros
- Organização do código
- Documentação com comentários Javadoc

---

## Como funciona o jogo

O jogo utiliza um tabuleiro com:

```txt
6 linhas
7 colunas
```

Cada posição do tabuleiro pode conter:

```txt
0 = posição vazia
1 = peça do jogador 1
2 = peça do jogador 2
```

O jogador escolhe uma coluna entre `1` e `7`.

A peça é colocada automaticamente na posição mais baixa disponível daquela coluna.

O jogo termina quando:

- Um jogador faz 4 peças seguidas
- O tabuleiro fica cheio e ocorre empate
- O jogador escolhe sair pelo menu

---

## Regras de vitória

O sistema verifica vitória de quatro formas:

### Horizontal

Quatro peças iguais na mesma linha.

```txt
1 1 1 1
```

### Vertical

Quatro peças iguais na mesma coluna.

```txt
1
1
1
1
```

### Diagonal de baixo para cima

Quatro peças iguais em diagonal ascendente.

```txt
      1
    1
  1
1
```

### Diagonal de cima para baixo

Quatro peças iguais em diagonal descendente.

```txt
1
  1
    1
      1
```

---

## Arquivos principais

### Main.java

Arquivo principal do projeto.

Contém toda a lógica do jogo, incluindo:

- Menu principal
- Inicialização do tabuleiro
- Impressão do tabuleiro
- Jogadas dos jogadores
- Validação de colunas
- Colocação das peças
- Verificação de vitória
- Verificação de empate
- Gravação dos resultados
- Leitura da leaderboard

---

### module-info.java

Arquivo de módulo do Java.

Define o módulo do projeto:

```java
module JogoEm4Linhas {
}
```

---

### resultados_connect4.txt

Arquivo onde são guardados os resultados das partidas.

Cada registro contém:

- Data e hora da partida
- Jogador vencedor ou empate
- Número de rodadas
- Estado final do tabuleiro

Exemplo:

```txt
[ 2026-01-09 21:40:49 ] Vencedor: Jogador 1 | Rodadas: 8
 0 0 0 0 0 0 0
 0 1 0 0 0 0 0
 0 1 0 0 0 0 0
 0 1 2 0 0 0 0
 0 1 2 0 0 0 0
 1 2 2 0 0 0 0
------------------==xx==------------------
```

---

### doc/

Pasta com a documentação gerada pelo Javadoc.

Para visualizar a documentação, abra o arquivo:

```txt
doc/index.html
```

no navegador.

---

## Pré-requisitos

Antes de rodar o projeto, instale:

- Java JDK 21
- Eclipse IDE ou outro editor compatível com Java

Verifique se o Java está instalado:

```bash
java --version
```

Verifique se o compilador Java está instalado:

```bash
javac --version
```

---

## Como rodar pelo Eclipse

1. Abra o Eclipse.
2. Clique em `File`.
3. Clique em `Import`.
4. Escolha `Existing Projects into Workspace`.
5. Selecione a pasta `JogoEm4Linhas`.
6. Importe o projeto.
7. Abra o arquivo:

```txt
src/jogo/Main.java
```

8. Clique com o botão direito no arquivo.
9. Selecione:

```txt
Run As > Java Application
```
---

## Menu do jogo

Ao iniciar o programa, o utilizador verá o menu:

```txt
--------------= Jogo em 4 linhas =--------------
1 - Jogar
2 - Leaderboard
3 - Sair
----------------------====----------------------
```

### Opção 1 - Jogar

Inicia uma nova partida.

### Opção 2 - Leaderboard

Mostra o histórico de partidas salvo no arquivo `resultados_connect4.txt`.

### Opção 3 - Sair

Encerra o programa.

---

## Exemplo de tabuleiro

Durante o jogo, o tabuleiro é mostrado no terminal:

```txt
0 0 0 0 0 0 0
0 0 0 0 0 0 0
0 0 0 0 0 0 0
0 0 0 0 0 0 0
0 0 0 0 0 0 0
1 2 1 2 0 0 0
```

Cada jogador escolhe uma coluna entre `1` e `7`.

---

## Principais métodos do projeto

### menu()

Mostra o menu principal do jogo e controla as opções escolhidas pelo utilizador.

---

### iniciarJogo()

Reinicia os parâmetros principais da partida.

---

### inicializarTabuleiro()

Preenche o tabuleiro com `0`, indicando que todas as posições estão vazias.

---

### imprimirTabuleiro()

Mostra o tabuleiro atual no terminal.

---

### jogar(int jogador)

Controla a jogada do jogador atual.

Recebe a coluna escolhida, valida a jogada e coloca a peça no tabuleiro.

---

### verificarDisponibilidadeDaColuna(int coluna, int jogador)

Verifica se a coluna escolhida ainda possui espaço disponível.

---

### colocarPeca(int coluna, int jogador)

Coloca a peça do jogador na posição correta da coluna escolhida.

---

### verificarVitoria(int jogador)

Verifica se o jogador atual venceu a partida.

---

### verificarHorizontal(int jogador)

Verifica se existe vitória na horizontal.

---

### verificarVertical(int jogador)

Verifica se existe vitória na vertical.

---

### verificarDiagonalCima(int jogador)

Verifica se existe vitória na diagonal de baixo para cima.

---

### verificarDiagonalBaixo(int jogador)

Verifica se existe vitória na diagonal de cima para baixo.

---

### gravarResultadoEmFicheiro(int jogadorVencedor, int totalRodadas)

Grava o resultado da partida no arquivo `resultados_connect4.txt`.

---

### leaderboard()

Lê o arquivo de resultados e mostra o histórico de partidas no terminal.

---

## Conceitos praticados

Este projeto trabalha conceitos importantes de Java, como:

- Matrizes bidimensionais
- Métodos
- Variáveis estáticas
- Entrada de dados com `Scanner`
- Tratamento de exceções
- Manipulação de arquivos com `BufferedReader`
- Manipulação de arquivos com `BufferedWriter`
- Uso de `FileReader`
- Uso de `FileWriter`
- Uso de `LocalDateTime`
- Uso de `DateTimeFormatter`
- Geração de documentação com Javadoc

---

## Status 

Projeto funcional para estudo e demonstração de um jogo de 4 em linha no terminal.
Implementados:

- Menu principal
- Tabuleiro 6x7
- Sistema de jogadas
- Validação de colunas
- Verificação de vitória
- Verificação de empate
- Registro de resultados
- Leaderboard
- Documentação Javadoc

---
