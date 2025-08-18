package collections;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.ForkJoinPool;

public class ParallelQuickSort {
    public void sort(int[] arr) {
        ForkJoinPool.commonPool().invoke(new QuickSortTask(arr, 0, arr.length - 1));
    }

    private static class QuickSortTask extends RecursiveAction {
        private final int[] arr;
        private final int low, high;

        QuickSortTask(int[] arr, int low, int high) {
            this.arr = arr;
            this.low = low;
            this.high = high;
        }

        @Override
        protected void compute() {
            if (low < high) {
                int pi = partition(arr, low, high);
                invokeAll(
                    new QuickSortTask(arr, low, pi - 1),
                    new QuickSortTask(arr, pi + 1, high)
                );
            }
        }

        private int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = (low - 1);
            for (int j = low; j < high; j++) {
                if (arr[j] < pivot) {
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            int temp = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = temp;
            return i + 1;
        }
    }
}
