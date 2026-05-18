import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Validação de números.");
        System.out.println("Por favor, insira um número Inteiro qualquer: ");
        int primeiroValor = sc.nextInt();

        System.out.println("Agora insira um segundo valor Inteiro: ");
        int segundoValor = sc.nextInt();

        if (primeiroValor > segundoValor) {
            System.out.println("O maior número é: " + primeiroValor);
        }
        else if (primeiroValor < segundoValor) {
            System.out.println("O maior valor é: " + segundoValor);
        }
        else {
            System.out.println("Os numeros sao iguais!");
        }

        sc.close();
        System.out.println("Programa finalizado.");
    }
}
