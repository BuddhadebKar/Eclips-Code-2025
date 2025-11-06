package Day12;

public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "programming";
		StringBuilder str2 = new StringBuilder() ;
		
		for(int i = 0; i< str.length()-1; i++) {
			for(int j= i+1; j < str.length(); j++) {
				if(str.charAt(i) == str.charAt(j)) {
					break;
				}
				else {
					str2.append(str.charAt(i));
					break;
				}
			}
		}
		System.out.println(str2);
	}

}
