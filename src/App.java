public class App {
    private static final int[] ARREGLO = {5, 10, 20, 2, 40, 33, 7, 22, 4, 39, 1};

    public static void main(String[] args) {
        View view = new View();

        while (true) {
            System.out.println("\n=== ORDEN ORIGINAL ===");
            view.printArray(ARREGLO);

            System.out.println("\nSeleccione el algoritmo:");
            System.out.println("1. Merge Sort");
            System.out.println("2. Quick Sort");
            System.out.println("3. Salir");
            System.out.print("Opción: ");

            int opcion = view.inputInt(1, 3);

            if (opcion == 3) {
                System.out.println("Saliendo...");
                break;
            }

            System.out.print("¿Mostrar pasos? (1 = sí, 2 = no): ");
            boolean pasos = view.inputInt(1, 2) == 1;

            int[] copia = ARREGLO.clone();

            switch (opcion) {
                case 1:
                    System.out.println("\n--- MERGE SORT ---");
                    MergeSort.mergeSort(copia, pasos);
                    break;

                case 2:
                    System.out.println("\n--- QUICK SORT ---");
                    QuickSort.quickSort(copia, 0, copia.length - 1, pasos);
                    if (!pasos) view.printArray(copia);
                    break;
            }
        }
    }
}
