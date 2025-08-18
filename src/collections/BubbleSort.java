package collections;

public class BubbleSort {

	 void sort(int arr[]) {
		int n = arr.length;
		for (int i =0; i < n-1; i++) {
//	        System.out.println("Used memory at i= "+i+": " + 
//	        	    (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");

			for (int j=0; j < n-i-1; j++) {
				if (arr[j] > arr[j+1]) {
					// swap arr[j] and arr[j+1]
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}

			}
		}
	}
	
//	public static void main(String[] args) {
//		long startTime = System.nanoTime();
//		int[] arr = new int[10_000_000];
//		for (int i = 0; i < arr.length; i++) {
//			arr[i] = (int)(Math.random() * arr.length);
//		}
//		BubbleSort.sort(arr);
//		System.out.println("Array sorted successfully. There are " +arr.length + " elements in the array, that took " + 
//				(System.currentTimeMillis() - startTime  / 1_000_000) + " milliseconds.");
//	}
}
