package Day2;

public class VowelsAndConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "hello";
		int vowel = 0;
		int conso = 0;
		
		for(int i = 0; i<str.length(); i++) {
			switch(str.charAt(i)) {
			case 'a':
				vowel++;
				break;
			case 'e':
				vowel++;
				break;
			case 'i':
				vowel++;
				break;
			case 'o':
				vowel++;
				break;
			case 'u':
				vowel++;
				break;
			default:
				conso++;
				break;
			}
		}
		System.out.println("vowel: "+vowel+"\nconso: "+conso);
	}

}
