package Day1;

import java.util.Arrays;

public class LargestSmallest {
	public static void main(String[] args) {
		int[] arr = {12, 45, 2, 67, 34};
//		Arrays.sort(arr);
//		System.out.println("Largest"+arr[arr.length-1]);
//		System.out.println("Smallest: "+arr[0]);
		int max = arr[0];
		int min = arr[0];
		for(int i = 0; i<arr.length; i++) {
			if(max<arr[i]) {
				max = arr[i];
			}
			if(min>arr[i]) {
				min = arr[i];
			}
		}
		System.out.println("Largest"+max);
		System.out.println("Smallest: "+min);
	}
}
