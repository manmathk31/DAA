
import java.util.*;

public class RandomizedQuickSort {

    static int partition(int[] a, int low, int high) {

        int pivot = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (a[j] <= pivot) {
                i++;

                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }

        int temp = a[i+1];
        a[i+1] = a[high];
        a[high] = temp;

        return i+1;
    }

    static int randomizedPartition(int[] a, int low, int high) {

        int randomIndex = low +
            (int)(Math.random() * (high-low+1));

        int temp = a[randomIndex];
        a[randomIndex] = a[high];
        a[high] = temp;

        return partition(a, low, high);
    }

    static void randomizedQuickSort(int[] a, int low, int high) {

        if (low < high) {

            int pi = randomizedPartition(a, low, high);

            randomizedQuickSort(a, low, pi-1);
            randomizedQuickSort(a, pi+1, high);
        }
    }

    public static void main(String[] args) {

        int[] a = {8, 3, 7, 2, 9, 4};

        randomizedQuickSort(a, 0, a.length-1);

        System.out.println(Arrays.toString(a));
    }
}
