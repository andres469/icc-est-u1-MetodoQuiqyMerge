import java.util.Arrays;

public class MergeSort {

    public static void mergeSort(int[] arr, boolean pasos) {
        mergeSortRec(arr, 0, arr.length - 1, pasos);
        System.out.println("\nResultado final:");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();
    }

    private static void mergeSortRec(int[] arr, int left, int right, boolean pasos) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSortRec(arr, left, mid, pasos);
            mergeSortRec(arr, mid + 1, right, pasos);
            merge(arr, left, mid, right);

            if (pasos) System.out.println("Paso: " + Arrays.toString(arr));
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
}
