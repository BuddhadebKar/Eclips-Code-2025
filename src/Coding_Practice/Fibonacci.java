package Coding_Practice;

public class Fibonacci {
	void solution() {
		int a = 0;
		int b = 1;
		System.out.println(a);
		System.out.println(b);
		for(int i = 0 ; i< 10; i++) {
			int c = a+b;
			a = b;
			b = c;
			System.out.println(c);
		}
	}
	public static void main(String[] args) {
		Fibonacci obj = new Fibonacci();
		obj.solution();
	}

}
