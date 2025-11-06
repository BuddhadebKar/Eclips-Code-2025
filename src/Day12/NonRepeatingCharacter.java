package Day12;

public class NonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "aabccbd";
		
		for(int i = 0; i<str.length()-1; i++) {
			for(int j = i+1; j<str.length(); j++) {
				if(str.charAt(i) == str.charAt(j)) {
					break;
				}
			}
		}
	}

}
