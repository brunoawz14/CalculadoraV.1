import java.util.Scanner;

public class Main {
    public static void main (String[]args) {
        Scanner input = new Scanner (System.in);
        char continuar = 's';

        do {
            System.out.print("Digite o primeiro numero: ");
            int num1 = input.nextInt();

            System.out.print("Digite o segundo numero: ");
            int num2 = input.nextInt();

            System.out.print("Escolha a sua operação +, - , *, /: ");
            String operacao = input.next();

            double Resultado;

            switch (operacao) {
                case "+":
                    Resultado = (num1 + num2);
                    break;
                case "-":
                    Resultado = (num1 - num2);
                    break;
                case "*":
                    Resultado = (num1 * num2);
                    break;
                case "/":
                    if (num2 != 0) {
                        Resultado = (double) num1 / num2;
                    } else {
                        System.out.print("erro na divisão ");
                        continue;
                    }
                    break;

                default:
                    System.out.print("Erro");
                    continue;


            }
            System.out.println("Resultado: " + Resultado);

            System.out.print("Deseja continuar? s/n ");
            continuar = input.next().charAt(0);

        }while (continuar == 's' || continuar == 'S');

        input.close();
        System.out.print("Calculadora encerrada");

    }
}