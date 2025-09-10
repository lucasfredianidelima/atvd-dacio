import java.util.Scanner;

public class Combinatoria {
    public static void main(String[] args) {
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
        sc.close();
    }
    private static long fatorial(int x) {
        long fat = 1;
        for (int i = 2; i <= x; i++) {
            fat *= i;
        }
        return fat;
    }
}
