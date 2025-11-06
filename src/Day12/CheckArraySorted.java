package Day12;

import java.util.Arrays;

public class CheckArraySorted {
	static boolean solution(int[] arr) {
		int[] arr2 = Arrays.copyOf(arr,arr.length);
		
		for(int i = 0; i<arr.length-2;i++) {
			for(int j = i+1; j<arr.length; j++) {
				if(arr[i]>arr[j]) {
					return false;
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 2, 6, 4, 5};
		System.out.println(CheckArraySorted.solution(arr));
	}

}
