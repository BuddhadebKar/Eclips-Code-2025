package Day3;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter your number: ");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		int count = 0;
		for(int i = 2; i<num/2; i++) {
			if(num%i == 0) {
				count++;
				break;
			}
		}
		if(count == 0) {
			System.out.println("Its a prime number ");
		}
		else {
			System.out.println("its not a prime");
		}
	}

}
