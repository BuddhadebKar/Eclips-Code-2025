package Day7;

public class ArithmeticExceptiomp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 5;
			int b = 0;
			int c = a/b;
			System.out.println(c);
		} catch(ArithmeticException e) {
			System.out.println("Error: Divided by zero not alowed!");
		}finally {
            System.out.println("Program executed.");
        }
	}

}
