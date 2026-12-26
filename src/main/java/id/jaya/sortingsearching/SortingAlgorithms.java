package id.jaya.sortingsearching;

public final class SortingAlgorithms {
    private SortingAlgorithms() {}

    public static long bubbleSort(int[] data) {
        long comparisons = 0;
        for (int i = 0; i < data.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < data.length - 1 - i; j++) {
                comparisons++;
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
        return comparisons;
    }

    public static long insertionSort(int[] data) {
        long comparisons = 0;
        for (int i = 1; i < data.length; i++) {
            int key = data[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (data[j] > key) {
                    data[j + 1] = data[j];
                    j--;
                } else {
                    break;
                }
            }
            data[j + 1] = key;
        }
        return comparisons;
    }
}
