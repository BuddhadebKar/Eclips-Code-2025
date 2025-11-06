package Day13;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int num = 1234;
		 int newNum = 0;
		 int rem = 0;
		 
		 while(num!=0) {
			 rem = num%10;
			 newNum = (newNum*10)+rem;
			 num = num/10;
		 }
		 System.out.println(newNum);
	}

}
