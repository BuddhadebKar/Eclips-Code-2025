package Day1;

public class Even_Odd {
	public static void main(String[] args) {
		int even = 0;
		int odd = 0;
        int[] arr = {1, 4, 7, 8, 10, 13, 15};
        
        for(int i = 0; i<arr.length ; i++) {
        	
        	if(arr[i]%2 == 0) {
        		even++;
        	}
        	else {
        		odd++;
        	}
        }
        System.out.println("Even count: "+even);
        System.out.println("Odd count: "+odd);
	}
}
