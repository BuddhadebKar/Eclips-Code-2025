package Day6;

import java.util.HashMap;

public class HashMapP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer,String> hp = new HashMap<>();
		
		hp.put(1, "Anjali");
		hp.put(2, "Ravi");
		hp.put(3, "Sohan");
		
		for(Integer key : hp.keySet()) {
            System.out.println("Roll No: " + key + ", Name: " + hp.get(key));
        }
		
	}

}
