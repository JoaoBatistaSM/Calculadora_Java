import com.sun.source.tree.Tree;

import java.util.Scanner;
public class MainApp {
        public static void main(String[] args) {
            Scanner teclado = new Scanner(System.in);
            Calculadora calc = new Calculadora();


            while (true) {
                System.out.println("1 - Somar");
                System.out.println("2 - Subtrair");
                System.out.println("3 - Multiplicar");
                System.out.println("4 - Dividir");
                System.out.println("0 - Sair");
                System.out.println("Escolha a opção !");
                int opcao = teclado.nextInt();

                if (opcao == 1) {
                    System.out.println("Digite a primeiro numero");
                    int a = teclado.nextInt();
                    System.out.println("Digite o segundo numero");
                    int b = teclado.nextInt();

                    int resultado = calc.somar(a, b);
                    System.out.println("O Resultado é: " + resultado);

                } else if (opcao == 2) {
                    System.out.println("Digite a primeiro numero");
                    int a = teclado.nextInt();
                    System.out.println("Digite o segundo numero");
                    int b = teclado.nextInt();
                    int resultado = calc.subtrair(a, b);
                    System.out.println("O Resuldado é: " + resultado);

                } else if (opcao == 3) {
                    System.out.println("Digite a primeiro numero");
                    int a = teclado.nextInt();
                    System.out.println("Digite o segundo numero");
                    int b = teclado.nextInt();
                    int resultado = calc.multiplicar(a, b);
                    System.out.println("O Resuldado é: " + resultado);

                }
                else if (opcao == 4) {
                    System.out.println("Digite a primeiro numero");
                    double a = teclado.nextInt();
                    System.out.println("Digite o segundo numero");
                    double b = teclado.nextInt();
                    double resultado = calc.dividir(a, b);
                    System.out.printf("O Resuldado: %.2f", resultado);
                }
                else if (opcao == 0) {
                    System.out.println("Programa Encerrado !!");
                    break;

                } else {
                    System.out.println("Opção inválda !.");
                }

                System.out.println();

            }
            teclado.close();
        }
}
