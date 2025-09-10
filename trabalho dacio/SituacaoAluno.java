import java.util.Scanner;

public class SituacaoAluno {
    public static void main(String[] args) {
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
        sc.close();
    }
}
