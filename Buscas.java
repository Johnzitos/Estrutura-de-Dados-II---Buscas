import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Buscas {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Integer> elementos = new ArrayList<>(Arrays.asList(1, 3, 4, 4, 5, 56, 645, 3, 5, 2, 54, 24, 5, 624, 43, 20));
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== Questões de Busca ===");
            System.out.println("1 - Busca Sequencial com While");
            System.out.println("2 - Busca de Chaves Múltiplas");
            System.out.println("3 - Vetor Randômico - Sequencial");
            System.out.println("4 - Vetor Randômico - Binária");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = leitor.nextInt();

            if (opcao == 1) {

                System.out.println("Digite o valor que voce deseja buscar: ");
                int chave = leitor.nextInt();

                int i = 0;
                int posicaoEncontrada = -1;

                while (i < elementos.size()) {
                    if (elementos.get(i) == chave) {
                        posicaoEncontrada = i;
                        break;

                    }
                    i++;
                }

                if (posicaoEncontrada == i) {

                    System.out.println("O valor encontrado está na posição " + posicaoEncontrada);

                } else {
                    System.out.println("Valor não encontrado na lista");
                }

            } else if (opcao == 2) {
                System.out.println("Digite o Valor que voce deseja buscar:");
                int chave = leitor.nextInt();
                List<Integer> posicoes = new ArrayList<>();

                int i = 0;

                while (i < elementos.size()) {
                    if (elementos.get(i) == chave) {
                        posicoes.add(i);

                    }
                    i++;
                }
                if (posicoes.isEmpty()) {
                    System.out.println("Este valor não foi encontrado na Lista");
                } else {
                    System.out.println("O valor " + chave + " está nas posição " + posicoes);
                }

            } 
            else if (opcao == 3) {
                System.out.println("Criando o Vetor de 100.000...");
                int[] vetor = new int[100000];
                Random gerador = new Random();
                
                for(int i = 0; i < vetor.length; i++){
                    vetor[i] = gerador.nextInt(10001);
                    
                }
                System.out.println("Digite o valor que voce deseja buscar:");
                int chave = leitor.nextInt();
                
                System.out.println("Iniciando Busca...");
                
                long tempoInicio = System.nanoTime();
                
                boolean encontrado = false;
                int i = 0;
                
                while (i < vetor.length){
                    if(vetor[i] == chave){
                    encontrado = true;
                    break;
                    }
                    i++;   
                }
                long tempoFim = System.nanoTime();
                
                long tempoTotal = tempoFim - tempoInicio;
                
                if(encontrado){
                    System.out.println("O valor foi encontrado na posição " + i);
                }else{
                    System.out.println("Não foi encontrado nenhum valor no vetor");
                    
                }
                System.out.println("O tempo de execução foi de " + tempoTotal);

            } 
            
else if (opcao == 4) {

                System.out.println("Criando o Vetor de 100.000...");
                int[] vetor = new int[100000];
                Random gerador = new Random();
                
                for(int i = 0; i < vetor.length; i++){
                    vetor[i] = gerador.nextInt(10001);
                }
                
                System.out.println("Digite o valor que voce deseja buscar:");
                int chave = leitor.nextInt();
                
                long tempoInicioC = System.nanoTime();
 
                Arrays.sort(vetor);
                
                int esq = 0;
                int dir = vetor.length - 1;
                int posicaoEncontrada = -1;
                
                while (esq <= dir) {
                    int meio = esq + (dir - esq) / 2;
                    if (vetor[meio] == chave) {
                        posicaoEncontrada = meio;
                        break;
                    } else if (vetor[meio] < chave) {
                        esq = meio + 1;
                    } else {
                        dir = meio - 1;
                    }
                }
                
                long tempoTotalC = System.nanoTime() - tempoInicioC;
                
                long tempoInicioS = System.nanoTime();
                
                esq = 0;
                dir = vetor.length - 1;
                
                while (esq <= dir) {
                    int meio = esq + (dir - esq) / 2;
                    if (vetor[meio] == chave) {
                        break;
                    } else if (vetor[meio] < chave) {
                        esq = meio + 1;
                    } else {
                        dir = meio - 1;
                    }
                }
                
                long tempoTotalS = System.nanoTime() - tempoInicioS;
                
                boolean encontrado = posicaoEncontrada >= 0;
                System.out.println("O valor foi encontrado? " + encontrado);
                System.out.println("O tempo de execucao com etapa de ordenacao foi de " + tempoTotalC);
                System.out.println("O tempo de execucao sem etapa de ordenacao foi de " + tempoTotalS);
            
            } 
            
            else if (opcao == 0) {
                System.out.println("Saindo do programa...");

            } else {
                System.out.println("Opção inválida! Por favor, escolha um número válido.");
            }
        }

        leitor.close();
    }
}
