
package jogo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 * Classe Main.
 */
public class Main {

	private static final int ROWS = 6;
    private static final int COLS = 7;
    private static int[][] tabuleiro = new int[ROWS][COLS];
    private static Scanner scanner = new Scanner(System.in);
    private static int jogadorAtual = 2;
    private static int rodada = 1;
    private static boolean fimDoJogo = false;
    private static boolean sairDoJogo = false;
    private static boolean encerrarPrograma = false;
    private static String nomeFicheiro = "resultados_connect4.txt";
    
    /**
     * Função do menu.
     * Contém a opção jogar, onde acontece o ciclo do jogo e a opção de jogar novamente no fim do jogo.
     * Contém a opção leaderboard.
     * Contém a opção sair do programa.
     */
    public static void menu() {
    	do{
    		try {			
	    		int menu = receberInt("--------------= Jogo em 4 linhas =-------------- \n1 - Jogar \n2 - Leaderboard \n3 - Sair \n----------------------====----------------------");
	    		
	    		switch(menu) {
	    			case 1:{
	    				iniciarJogo();
	    				while(!sairDoJogo){
		    	    		while(!fimDoJogo){  		
		    	        		if(jogadorAtual == 1) {
		    	        			jogadorAtual = 2;
		    	        		}else if(jogadorAtual == 2) {
		    	        			jogadorAtual = 1;
		    	        		}		
		    	        		jogar(jogadorAtual);  		
		    	        	}
		    	    		
		    	    		try {			
		    		    		int jogarNovamente = receberInt("Fim do jogo, deseja jogar novamente? \n1 - Sim \n0 - Não");
		    		    		
		    		    		if(jogarNovamente == 1) {
		    		    			iniciarJogo();
		    		    		}else if(jogarNovamente == 0) {
		    		    			sairDoJogo = true;
		    		    			limparConsole();
		    		    		}else {
		    		    			throw new IllegalArgumentException();
		    		    		}
		    	    		}catch(IllegalArgumentException e) {
		    					System.out.println("Opção inválida.");
		    					timer(1);
		    				}	
		    	    		
		    	    	}
	    			};break;
	    			case 2:leaderboard();break;
	    			case 3:{
	    				System.out.println("Adeus!"); 
	    				encerrarPrograma = true;
	    			};break;
	    			default: throw new IllegalArgumentException();
	    		}
	    		
    		}catch(IllegalArgumentException e) {
				System.out.println("Opção inválida.");
				timer(1);
			}	
    	}while(!encerrarPrograma);
    	
    }
    
    /**
     * Função que inicia os parâmetros jogo.
     */
    public static void iniciarJogo() {
    	inicializarTabuleiro();
		jogadorAtual = 2;
		fimDoJogo = false;
		sairDoJogo = false;
	    rodada = 1;
    }

    /**
	 * Função que inicia o tabuleiro, preenchendo todos os elementos com 0.
	 * 0 Representa que não há nenhuma peça inserida na posição.
	 * */
    public static void inicializarTabuleiro() {
    	for(int i = 0; i<tabuleiro.length;i++) {
			for(int j = 0; j<tabuleiro[i].length;j++){
				tabuleiro[i][j] = 0;	
			}
		}
    }

    /**
	 * Função que imprime o tabuleiro.
	 * 0 Representa que não há nenhuma peça inserida na posição.
	 * 1 Representa a peça do jogador 1.
	 * 2 Representa a peça do jogador 2.
	 * */
    public static void imprimirTabuleiro() {
    	for(int i = 0; i<tabuleiro.length;i++) {
			for(int j = 0; j<tabuleiro[i].length;j++) {
				System.out.print(tabuleiro[i][j] + " ");
			}
			System.out.println(" ");
		}
    }

    /**
	 * Função base do jogo.
	 * Imprime o tabuleiro e as instruções, recebe o valor da coluna e verifica.
	 * Enquanto a coluna não for válida (se o número não estiver entre 1-7 ou a coluna estiver cheia), a jogada não acontece.
	 * Quando a coluna é válida, a peça é colocada e é somado uma rodada.
	 * @param jogador Recebe o valor do jogador atual.
	 * */
    public static void jogar(int jogador) {
    	
    	boolean colunaValida = false;
    	int coluna = 0;
    	
    	do {
    		try {
    			limparConsole();
	    		imprimirTabuleiro();
	    		System.out.println(" ");
	    		System.out.println("Rodada: " + rodada +" Vez do jogador " + jogador);
	    		System.out.println(" ");
	        	coluna = receberInt("Escolha a coluna que quer jogar: (1-7)");
	        	
	        	if(coluna < 1 || coluna > 7) {
	        		throw new IllegalArgumentException();
	        	}else if(!(verificarDisponibilidadeDaColuna(coluna,jogador))){
	        		System.out.println("Esta coluna está cheia!");
	        		timer(1);
	        	}else {
	        		colocarPeca(coluna,jogador);
	        		rodada++;
	        		colunaValida = true;
	        	}
        	}catch(IllegalArgumentException e) {
				System.out.println("Colunas existentes entre 1 e 7.");
				timer(1);
			}	
    	}while(!colunaValida);
    	
    	if(rodada == 43 && !fimDoJogo) {
    		System.out.println("---------------------------------");
			System.out.println("             EMPATE!             ");
			System.out.println("---------------------------------");
			gravarResultadoEmFicheiro(0, rodada - 1);
			imprimirTabuleiro(); 
			fimDoJogo = true;
    	}
    }
    
    /**
     * Função que verifica se a coluna está cheia.
     * @param coluna Recebe o valor da coluna a ser verificada.
     * @param jogador Recebe o valor do jogador atual.
     * @return return false (caso a coluna esteja cheia) ou return true (caso a coluna esteja disponível).
     * */   
    public static boolean verificarDisponibilidadeDaColuna(int coluna, int jogador) {
    	int indexColuna = coluna - 1;
    	
    	if(tabuleiro[0][indexColuna] != 0) {
    		return false;
    	}else {
    		return true;
    	}
    }
    
    /**
     * Função que coloca a peça na coluna.
     * A partir da 7° rodada, começa a verificação da vitória.
     * @param coluna Recebe o valor da coluna a ser utilizada.
     * @param jogador Recebe o valor do jogador atual.
     * */
    public static void colocarPeca(int coluna, int jogador) {
    	int indexLinha = 5;
    	int indexColuna = coluna - 1;

    	while(tabuleiro[indexLinha][indexColuna] != 0) {
    		indexLinha = indexLinha -1;
		}
    	
    	tabuleiro[indexLinha][indexColuna] = jogador;
    	
    	if(rodada > 6) {
    		verificarVitoria(jogador);
    	}
    }
    
    /**
     * Função que verifica a vitoria do jogador de forma horizontal, vertical e nas diagonais.
	 * Em caso de vitória, imprime o vencedor e o tabuleiro final do jogo
	 * @param jogador Recebe o valor do jogador atual.
	 * */
	public static void verificarVitoria(int jogador) {		
		if (verificarHorizontal(jogador) ||
				verificarVertical(jogador) ||
				verificarDiagonalCima(jogador) ||
				verificarDiagonalBaixo(jogador)) {

			System.out.println("---------------------------------");
			System.out.println("    O VENCEDOR É O JOGADOR " + jogador + "!    ");
			System.out.println("---------------------------------");
			gravarResultadoEmFicheiro(jogador, rodada - 1);
			imprimirTabuleiro(); 
			fimDoJogo = true;
		}
	}

	/**
     * Função que verifica se existe vitoria do jogador pela horizontal.
	 * @param jogador Recebe o valor do jogador atual.
	 * @return true (em caso de vitória) ou false (caso não tenha vitória).
	 * */
	public static boolean verificarHorizontal(int jogador) {
		
		for(int lin = 0; lin < ROWS; lin++) {
			int count = 0;
			for(int col=0; col < COLS;col++) {
				
				if (tabuleiro[lin][col] == jogador) {
					count++;
				} else {
					count = 0;
				}
				
				if (count >= 4) {return true;}
			}
		}
		
		return false;
	}

	/**
     * Função que verifica se existe vitoria do jogador pela vertical.
	 * @param jogador Recebe o valor do jogador atual.
	 * @return true (em caso de vitória) ou false (caso não tenha vitória).
	 * */
	public static boolean verificarVertical(int jogador) {
		
		for(int col = 0; col < COLS; col++) {
			int count = 0;

			for(int lin = 0; lin < ROWS; lin++) {
				
				if (tabuleiro[lin][col] == jogador) {
					count++;
				} else {
					count = 0;
				}
				
				if (count >= 4) {return true;}
			}
		}
		return false;
	}
	
	/**
     * Função que verifica se existe vitoria do jogador pela diagonal de baixo para cima.
     * A verificação só precisa começar nas 3 linhas de baixo e 4 colunas mais a esquerda.
	 * @param jogador Recebe o valor do jogador atual.
	 * @return true (em caso de vitória) ou false (caso não tenha vitória).
	 * */
	public static boolean verificarDiagonalCima(int jogador) {
		for (int lin = ROWS - 1; lin >= 3;lin--) {
			for(int col = 0; col <= COLS - 4; col++) {
				if (tabuleiro[lin][col] == jogador &&
						tabuleiro [lin - 1][col + 1] == jogador &&
						tabuleiro [lin - 2][col + 2] == jogador &&
						tabuleiro [lin - 3][col + 3] == jogador) {
					return true;
				}
			}
		}
		return false;
	}

	/**
     * Função que verifica se existe vitoria do jogador pela diagonal de cima para baixo.
     * A verificação só precisa começar nas 3 linhas de cima e 4 colunas mais a esquerda.
	 * @param jogador Recebe o valor do jogador atual.
	 * @return true (em caso de vitória) ou false (caso não tenha vitória).
	 * */
	public static boolean verificarDiagonalBaixo(int jogador) {
		for (int lin = 0; lin <= ROWS - 4;lin++) {
			for(int col = 0; col <= COLS - 4; col++) {
				if (tabuleiro[lin][col] == jogador &&
						tabuleiro [lin + 1][col + 1] == jogador &&
						tabuleiro [lin + 2][col + 2] == jogador &&
						tabuleiro [lin + 3][col + 3] == jogador) {
					return true;
				}
			}
		}
		return false;
	}
	
	/**
     * Função para gravar o resultado do jogo no ficheiro.
     * @param jogadorVencedor Recebe o valor do jogador que venceu o jogo.
     * @param totalRodadas Recebe o valor total das rodadas, que o jogo teve até ser interrompido.
     * */
	public static void gravarResultadoEmFicheiro(int jogadorVencedor, int totalRodadas) {
		try(BufferedWriter ficheiro = new BufferedWriter(new FileWriter(nomeFicheiro,true))){		
			if(jogadorVencedor != 0) {
				ficheiro.write("[ " + tempo() + " ] Vencedor: Jogador " + jogadorVencedor + " | Rodadas: " + totalRodadas);
				ficheiro.newLine();
			}else {
				ficheiro.write("[ " + tempo() + " ] EMPATE | Rodadas: " + totalRodadas);
				ficheiro.newLine();
			}
			
			for(int i = 0; i<tabuleiro.length;i++) {
				for(int j = 0; j<tabuleiro[i].length;j++) {
					ficheiro.write(" " + tabuleiro[i][j]);
				}
				ficheiro.newLine();
			}
			
			ficheiro.write("------------------==xx==------------------");
			ficheiro.newLine();
			
		} catch (IOException e) {
			System.out.println("Erro ao escrever ficheiro.");
			e.printStackTrace();
		}
	}
		
	/**
     * Função para ler o ficheiro e ver a leaderboard do jogo.
     * */
	public static void leaderboard() {
		File ficheiro = new File(nomeFicheiro);
		
		if(ficheiro.exists()) {
			
			try(BufferedReader leitor = new BufferedReader(new FileReader(nomeFicheiro))){
				
				limparConsole();
				
				String linha;
				
				while((linha = leitor.readLine()) != null) {
					System.out.println(linha);
				}
				
				timer(3);
				
			} catch (FileNotFoundException e) {
				System.out.println("ERRO! Ficheiro não existe.");
				timer(1);
				limparConsole();
			} catch (IOException e) {
				System.out.println("Erro ao ler ficheiro.");
				timer(1);
				limparConsole();
			}
			
		}else {
			System.out.println("A leaderboard está vazia, tente jogar para ter registros.");
			timer(2);
			limparConsole();
		}
	}
	
	/**
     * A função faz um ciclo para levar as informações anteriores mais para cima,
     * causando o efeito de limpar o console.
     * */
    public static void limparConsole() {
    	for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    /**
     * Função para receber a informação do tempo atual.
     * O tempo atual contém ano, mês, dia, Horas, Minutos e Segundos.
     * @return String LocalDateTime.now() com o formatter yyyy-MM-dd HH:mm:ss.
     * */
    public static String tempo() {
    	LocalDateTime agora = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		return agora.format(formatter);
    }
    
    /**
	 * Função para ter um timer nas operações do console.
	 * @param segundos Recebe os segundos de interrupção (int).
	 */
	public static void timer(int segundos) {
		try {
			Thread.sleep(segundos*1000);
		}catch(InterruptedException ie) {
			ie.printStackTrace();
		}
	}
    
	/**
	 * Função para apresentar uma mensagem no console e, logo em seguida, receber um elemento inteiro do user.
	 * @param texto Recebe o texto a ser apresentado no console (String).
	 * @return int n (caso o número recebido seja válido) ou -1 (caso seja inválido).
	 */
	public static int receberInt(String texto) {
		try{
			System.out.println(texto);
			
			int n = Integer.parseInt(scanner.nextLine());
			
			return n;
		}catch(NumberFormatException e) {
			System.out.println("Erro! Número inválido");
			timer(1);
			return -1;
		}
	}
	
	/**
     * Função main.
     * @param args String[] args
     * */
    public static void main(String[] args) {
        menu();
    }
    
    
}