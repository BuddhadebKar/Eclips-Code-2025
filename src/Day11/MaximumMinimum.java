package Day11;

public class MaximumMinimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {12,8,5,14,9,10,6};
		int max = arr[0];
		int min = arr[0];
		
		for(int i = 0; i<arr.length; i++) {
			if(max<arr[i]) {
				max = arr[i];
			}
			if(min>arr[i]) {
				min = arr[i];
			}
		}
		System.out.println("max: "+max+"\nmin:"+min);
			
	}

}
