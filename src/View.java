import java.util.Scanner;

public class View {
    private Scanner sc = new Scanner(System.in);

    public void printArray(int[] arr) {
        for (int n : arr) System.out.print(n + " ");
        System.out.println();
    }

    public int inputInt(int min, int max) {
        while (true) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                if (n >= min && n <= max) return n;
            } else sc.next();
            System.out.print("Entrada inválida. Intente: ");
        }
    }
}
