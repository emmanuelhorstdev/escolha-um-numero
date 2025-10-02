import java.util.Scanner;

public class escolhaUmNumero {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite um número inteiro:");
        int numeroUm = scanner.nextInt();

        System.out.println("Agora digite outro numero inteiro:");
        int numeroDois = scanner.nextInt();

        if (numeroUm > numeroDois) {
            System.out.println("O maior número é " + numeroUm);
        } else if (numeroDois > numeroUm) {
            System.out.println("O maior número é " + numeroDois);
        } else {
            System.out.println("Os dois números são iguais!");
        }

        scanner.close();


    }

}
