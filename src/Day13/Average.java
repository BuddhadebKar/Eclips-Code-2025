package Day13;

public class Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int[] arr = {3, 6, 1, 8, 4};
        int sum = 0;
        for(int i = 0; i<arr.length; i++) {
        	sum+=arr[i];
        }
        double average = (double)sum/arr.length;
        System.out.println(average);
	}

}
