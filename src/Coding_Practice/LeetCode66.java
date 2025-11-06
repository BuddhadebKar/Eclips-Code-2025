package Coding_Practice;

import java.util.Arrays;

public class LeetCode66 {
	public int[] plusOne(int[] digits) {
		int sum = 0;
		for (int i = 0; i < digits.length; i++) {
			sum = (sum * 10) + digits[i];
			System.out.println(sum);
		}
		

		int num = sum + 1;
		String str = String.valueOf(num);
		System.out.println(str);
		int[] op = new int[str.length()];
		for (int i = 0; i < str.length(); i++) {
			op[i] = str.charAt(i)-'0';
		}

		return op;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LeetCode66 obj = new LeetCode66();
		int arr[] = {9,8,7,6,5,4,3,2,1,2};
		System.out.println(Arrays.toString(obj.plusOne(arr)));
		}
}
