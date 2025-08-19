package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
//    	long startTime = System.currentTimeMillis();
//        int[] arr = new int[100_000_000];
//        for (int i = 0; i < arr.length; i++) {
//            arr[i] = (int)(Math.random() * arr.length);
//        }
//        BubbleSort bs = new BubbleSort();
//        bs.sort(arr);
//        System.out.println("Array sorted successfully with BubbleSort. There are " +arr.length + " elements in the array, that took " + 
//						   (System.currentTimeMillis() - startTime  + " milliseconds."));
//        System.out.println("Used memory: " + 
//        	    (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");
//        System.gc();
        
        long startTime2 = System.currentTimeMillis();
        int[] arr2 = new int[100_000_000];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = (int)(Math.random() * arr2.length);
        }
        
       QuickSort qs = new QuickSort();
       qs.sort(arr2);
       System.out.println("Array sorted successfully with QuickSort. There are " +arr2.length + " elements in the array, that took " + 
						   (System.currentTimeMillis() - startTime2  + " milliseconds."));
       System.out.println("Used memory: " + 
       	    (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");
       System.gc();
       
       long startTime3 = System.currentTimeMillis();
       int[] arr3 = new int[100_000_000];
       for (int i = 0; i < arr3.length; i++) {
           arr3[i] = (int)(Math.random() * arr3.length);
       }
       MergeSort ms = new MergeSort();
       ms.sort(arr3);
       System.out.println("Array sorted successfully with MergeSort. There are " +arr2.length + " elements in the array, that took " + 
			   (System.currentTimeMillis() - startTime3  + " milliseconds."));
       System.out.println("Used memory: " + 
    		   (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");
       System.gc();
       
       long startTime4 = System.currentTimeMillis();
       Set<Integer> set = new HashSet<>();
       for (int i = 0; i < 100_000_000; i++) {
           set.add( (int)(Math.random() * 100_000) );
       }
       Arrays.sort(set.toArray());
       System.out.println("Array sorted successfully with Set class. There are " +arr2.length + " elements in the array, that took " + 
			   (System.currentTimeMillis() - startTime4  + " milliseconds."));
       System.out.println("Used memory: " + 
    		   (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");       
       System.gc();
       
       long startTime5 = System.currentTimeMillis();
       
//       System.out.println("Used memory: " + 
//       	    (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");
       List<Integer> list= new ArrayList<>();
       for (int i = 0; i < 100_000_000; i++) {
           list.add((int)(Math.random() * 100_000));
       }
//       Collections.sort(list);
       Arrays.sort(list.toArray());
       System.out.println("Array sorted successfully with List class. There are " +arr2.length + " elements in the array, that took " + 
			   (System.currentTimeMillis() - startTime5  + " milliseconds."));
       System.out.println("Used memory: " + 
    		   (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");       

       long startTime6 = System.currentTimeMillis();
       
     Set<Integer> tree= new TreeSet<>();
     for (int i = 0; i < 100_000_000; i++) {
         tree.add((int)(Math.random() * 100_000));
     }
     Arrays.sort(tree.toArray());
     System.out.println("Array sorted successfully with TreeSet class. There are " +arr2.length + " elements in the array, that took " + 
			   (System.currentTimeMillis() - startTime6  + " milliseconds."));
     System.out.println("Used memory: " + 
  		   (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) + " bytes");       


    }
}

