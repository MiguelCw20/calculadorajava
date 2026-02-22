import java.util.Scanner;
//Isso so foi pra lembrar kkkk treco easy de fazer.
public class calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("digite um valor:");
        double valor1 = scanner.nextDouble();
        
        System.out.println("digite outro valor:");
        double valor2 = scanner.nextDouble();

       System.out.println("\n escolha uma operação:");
        System.out.println("1-Soma");
        System.out.println("2-Subtração");
        System.out.println("3-Multiplicação");
        System.out.println("4-Divisão");
        
        System.out.println("Opção:");
        int opcao= scanner.nextInt();

        double resultado = 0;
        
        switch (opcao) {
            case 1:
                resultado = valor1 + valor2;
                System.out.println("Resultado da soma: " + resultado);
                break;
            case 2:
                 resultado = valor1 - valor2;
                 System.out.println("Resultado da subtração: " + resultado);
                 break;
            case 3:
                 resultado = valor1 * valor2;
                 System.out.println("Resultado da multiplicação: " + resultado);
                 break;
            case 4:
                 if (valor2 != 0) {
                     resultado = valor1 / valor2;
                     System.out.println("Resultado da divisão: " + resultado);
                 } else {
                     System.out.println("Erro: divisão por zero não é permitida.");
                 }
                 break;
            default:
                System.out.println("Opção inválida.");
                break;
        }
        scanner.close();
   
          }      }