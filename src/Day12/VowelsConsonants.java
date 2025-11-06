package Day12;

public class VowelsConsonants {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello6";
		str.toLowerCase();
		int i = str.length() - 1;
		int vCount = 0, cCount = 0;
		while (i >= 0) {
			char choise = str.charAt(i);

			if (Character.isLetter(choise)) {
				switch (choise) {
				case 'a':
					vCount++;
					break;
				case 'e':
					vCount++;
					break;
				case 'i':
					vCount++;
					break;
				case 'o':
					vCount++;
					break;
				case 'u':
					vCount++;
					break;
				default:
					cCount++;
					break;
				}
			}

			i--;
		}
		System.out.println("Vowels :" + vCount + "\nConsonent : " + cCount);

	}

}
