import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int valorFinal = 10;
        int valorInicial = 1;
        int opt;

        try (Scanner entrada = new Scanner(System.in)) {
            IterativoVsRecursivoExemploSimples iterativoVsRecursivo;
            TrabalhandoComVetor trabalhandoComVetor;
            Fibonacci fibonacci;
            Fatorial fatorial; // Sua classe de fatorial

            do {
                System.out.println("Escolha a opção desejada");
                System.out.println("1: \t Impressão iterativa");
                System.out.println("2: \t Impressão recursiva (estudante)");
                System.out.println("3: \t Impressão recursiva (professor)");
                System.out.println("4: \t Fibonacci iterativo");
                System.out.println("5: \t Fibonacci recursivo");
                System.out.println("6: \t Trabalhando com vetor");
                System.out.println("7: \t Fatorial iterativo");
                System.out.println("8: \t Fatorial recursivo");
                System.out.println("0: \t SAIR");
                System.out.print(":> ");
                try {
                    opt = entrada.nextInt();
                    switch (opt) {
                        case 1:
                            iterativoVsRecursivo = new IterativoVsRecursivoExemploSimples(valorFinal);
                            System.out.println("Iterativo");
                            iterativoVsRecursivo.imprimirIterativo(valorInicial);
                            break;
                        case 2:
                            iterativoVsRecursivo = new IterativoVsRecursivoExemploSimples(valorFinal);
                            System.out.println("Recursivo (estudante)");
                            iterativoVsRecursivo.imprimirRecursivo(valorInicial);
                            break;
                        case 3:
                            iterativoVsRecursivo = new IterativoVsRecursivoExemploSimples(valorFinal);
                            System.out.println("Recursivo (professor)");
                            iterativoVsRecursivo.imprimirRecursivoFabricio(valorInicial, valorFinal);
                            break;
                        case 4:
                            System.out.println();
                            System.out.println("Fibonacci iterativo");
                            System.out.print("Informe a quantidade de elementos da série de FIBONACCI que deseja exibir:\\> ");
                            int nesimaPosicao4 = entrada.nextInt();
                            fibonacci = new Fibonacci(nesimaPosicao4);
                            if(nesimaPosicao4 > 0){
                                long[] res = fibonacci.fibonacciIterativo();
                                for (int i = 0; i < res.length; i++) {
                                    if (i > 0) System.out.print(", ");
                                    System.out.print(res[i]);
                                }
                            } else {
                                System.out.println("FIBONACCI: VOCÊ PRECISA INFORMAR UM VALOR MAIOR DO QUE ZERO!!!");
                            }
                            break;
                        case 5:
                            System.out.println();
                            System.out.println("Fibonacci recursivo");
                            System.out.print("Informe a quantidade de elementos da série de FIBONACCI que deseja exibir:\\> ");
                            int nesimaPosicao5 = entrada.nextInt();
                            fibonacci = new Fibonacci(nesimaPosicao5);
                            if(nesimaPosicao5 > 0){
                                long[] res = fibonacci.fibonacciRecursivo();
                                for (int i = 0; i < res.length; i++) {
                                    if (i > 0) System.out.print(", ");
                                    System.out.print(res[i]);
                                }
                            } else {
                                System.out.println("FIBONACCI: VOCÊ PRECISA INFORMAR UM VALOR MAIOR DO QUE ZERO!!!");
                            }
                            break;
                        case 6:
                            trabalhandoComVetor = new TrabalhandoComVetor(valorFinal);
                            trabalhandoComVetor.inicializarVetorSequencial();
                            int[] retorno = trabalhandoComVetor.retornarVetor();
                            System.out.println("Elementos do vetor: ");
                            for (int i = 0; i < valorFinal; i++) {
                                System.out.println(retorno[i]);
                            }
                            break;
                        case 7:
                            System.out.println("\nFatorial Iterativo");
                            System.out.print("Informe o número:\\> ");
                            int num7 = entrada.nextInt();
                            fatorial = new Fatorial();
                            long res7 = fatorial.calcularIterativo(num7);
                            System.out.println("Resultado: " + (res7 == -1 ? "Erro" : res7));
                            break;
                        case 8:
                            System.out.println("\nFatorial Recursivo");
                            System.out.print("Informe o número:\\> ");
                            int num8 = entrada.nextInt();
                            fatorial = new Fatorial();
                            long res8 = fatorial.calcularRecursivo(num8);
                            System.out.println("Resultado: " + (res8 == -1 ? "Erro" : res8));
                            break;
                        default:
                            if(opt != 0) System.out.println("Opção inválida, tente novamente...");
                            break;
                    }
                    System.out.println("\n---");
                } catch (InputMismatchException e) {
                    System.out.println("################################");
                    System.out.println("VOCÊ INSERIU UM VALOR NÃO NUMÉRICO!!");
                    System.out.println("PRESSIONE QUALQUER TECLA PARA TENTAR NOVAMENTE, OU, 0 (ZERO) PARA SAIR: ");
                    entrada.next(); 
                    opt = -1;
                }
            } while (opt != 0);
        }

        System.out.println("Programa finalizado!!!");
    }
}