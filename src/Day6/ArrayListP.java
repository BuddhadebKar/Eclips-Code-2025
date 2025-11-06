package Day6;

import java.util.ArrayList;

public class ArrayListP {
	public static void main(String[] args) {
		ArrayList<String> al = new ArrayList<>();
		
		al.add("Buddha");
		al.add("Ravi");
		al.add("Shohan");
		
		for(String name: al) {
			System.out.println(name);
		}
		
		al.remove(0);
		for(String name: al) {
			System.out.println(name);
		}
		
		al.add("Sana");
		for(String name: al) {
			System.out.println(name);
		}
		
		System.out.println(al.get(0));
		
		System.out.println("Direct");		
	}
}
