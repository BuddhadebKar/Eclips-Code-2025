package Day8;

// method over loading
public class PolymarfizamP {
	PolymarfizamP(){
		System.out.println("first method");
	}
	PolymarfizamP(int num){
		this();
		System.out.println("second method age is : "+ num);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PolymarfizamP obj = new PolymarfizamP(90);
	}

}
