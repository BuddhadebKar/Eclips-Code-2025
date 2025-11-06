package Day11;

public class PalindromString {
	static String solution(String str) {

		int i = 0;
		int j = str.length()-1;
		while (i < j) {
			if (str.charAt(i) != str.charAt(j)) {
				return "not a palindrom string";
			}
			i++;
			j--;
		}
		return "Its a palindrom string";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abbaa";
		System.out.println(PalindromString.solution(str));
	}

}
