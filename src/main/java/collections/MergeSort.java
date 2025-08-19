package collections;

public class MergeSort {

	void sort(int[] arr2) {
		int n = arr2.length;
		if (n < 2) {
			return; // Array is already sorted
		}
		
		int mid = n / 2;
		int[] left = new int[mid];
		int[] right = new int[n - mid];
		
		for (int i = 0; i < mid; i++) {
			left[i] = arr2[i];
		}
		for (int i = mid; i < n; i++) {
			right[i - mid] = arr2[i];
		}
		
		sort(left);
		sort(right);
		
		merge(arr2, left, right);	
	}

	private void merge(int[] arr2, int[] left, int[] right) {
		// TODO Auto-generated method stub
		int i = 0, j = 0, k = 0;
		while (i < left.length && j < right.length) {
			if (left[i] <= right[j]) {
				arr2[k++] = left[i++];
			} else {
				arr2[k++] = right[j++];
			}
		}
		while (i < left.length) {
			arr2[k++] = left[i++];
		}
	}

}
