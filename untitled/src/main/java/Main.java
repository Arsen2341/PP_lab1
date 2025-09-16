import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N;

        System.out.print("Введіть кількість перших чисел Люка N: ");
        N = scanner.nextInt();

        LucasNumber[] numbers = new LucasNumber[N];

        System.out.println("\nПерші " + N + " чисел Люка:");
        for (int i = 0; i < N; i++) {
            long value = LucasNumber.calculateLucas(i);
            numbers[i] = new LucasNumber(i, value);
            System.out.println(numbers[i] + (numbers[i].isSquare() ? "  <-- квадрат" : ""));
        }

        System.out.println("\nЧисла Люка, що є квадратами:");
        boolean found = false;
        for (LucasNumber num : numbers) {
            if (num.isSquare()) {
                System.out.println(num);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Серед перших " + N + " чисел Люка квадратів немає.");
        }
    }
}
