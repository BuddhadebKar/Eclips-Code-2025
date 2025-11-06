package Day6;

import java.util.HashSet;

public class HashSetP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<Integer> hs = new HashSet<>();
		
		int[] nums = {1, 2, 2, 3, 4, 4, 5};
		for(int num: nums) {
			hs.add(num);
		}
		
		System.out.println(hs);
	}

}
