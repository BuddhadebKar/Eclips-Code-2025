package Day12;

import java.util.Arrays;

public class SecondLargest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {20, 5, 10, 18, 20, 18};
		Arrays.sort(arr);
		int max = arr[arr.length-1];
		int sMax = 0;
		
		for(int i =arr.length-2; i>=0; i--) {
			if(max > arr[i]) {
				System.out.println("Second largest : "+arr[i]);
				return;
			}
		}
		
		System.out.println(sMax);
	}

}
