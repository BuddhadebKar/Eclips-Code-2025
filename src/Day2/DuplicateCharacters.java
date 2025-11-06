package Day2;

public class DuplicateCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "programming";
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i<str.length(); i++) {
			for(int j = i+1; j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					break;
				}
				else {
					sb.append(str.charAt(i));
					break;
				}
			}
		}
		
		System.out.println(sb.toString());
	}

}
