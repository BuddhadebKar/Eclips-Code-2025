package Day2;

public class Plindrom {
	boolean solution() {
		String str = "madam";
		int i = 0; 
		int j = str.length()-1;
		
		while(i<j) {
			if(str.charAt(i) != str.charAt(j)) {
				return false;
			}
			i++;
			j--;
			
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Plindrom obj = new Plindrom();
		System.out.println(obj.solution());
	}

}
