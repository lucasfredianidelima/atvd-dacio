import java.util.Scanner;

public class Algoritmos {
    public static void listaDivisores() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        System.out.print("Divisores: ");
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void mdcEuclides() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println("MDC: " + a);
    }

    public static void situacaoAluno() {
        Scanner sc = new Scanner(System.in);
        double soma = 0;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Digite a nota " + i + ": ");
            soma += sc.nextDouble();
        }
        double media = soma / 4;
        if (media >= 7) {
            System.out.println("Aprovado por média");
        } else if (media >= 4) {
            System.out.println("Final");
        } else {
            System.out.println("Reprovado");
        }
    }

    public static void combinatoria() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite n: ");
        int n = sc.nextInt();
        System.out.print("Digite k: ");
        int k = sc.nextInt();
        if (n < k) {
            System.out.println("n deve ser maior ou igual a k");
        } else {
            long resultado = fatorial(n) / (fatorial(k) * fatorial(n - k));
            System.out.println("Combinatória de " + n + " elementos tomados " + k + " a " + k + ": " + resultado);
        }
    }

    private static long fatorial(int x) {
        long fat = 1;
        for (int i = 2; i <= x; i++) {
            fat *= i;
        }
        return fat;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escolha o algoritmo:");
        System.out.println("1 - Lista dos divisores");
        System.out.println("2 - MDC pelo método de Euclides");
        System.out.println("3 - Situação do aluno");
        System.out.println("4 - Combinatória");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();
        switch (opcao) {
            case 1:
                listaDivisores();
                break;
            case 2:
                mdcEuclides();
                break;
            case 3:
                situacaoAluno();
                break;
            case 4:
                combinatoria();
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}
