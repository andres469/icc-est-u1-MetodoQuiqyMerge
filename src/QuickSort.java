import java.util.Arrays;

public class QuickSort {

    public static void quickSort(int[] arr, int low, int high, boolean pasos) {
        if (low < high) {
            int pi = partition(arr, low, high);

            if (pasos) System.out.println("Paso: " + Arrays.toString(arr));

            quickSort(arr, low, pi - 1, pasos);
            quickSort(arr, pi + 1, high, pasos);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivote = arr[high];
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            if (arr[j] < pivote) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }

        int temp = arr[i + 1]; 
        arr[i + 1] = arr[high]; 
        arr[high] = temp;

        return i + 1;
    }
}
