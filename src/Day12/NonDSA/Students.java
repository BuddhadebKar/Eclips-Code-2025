package Day12.NonDSA;

public class Students {
	Students(){
		
		System.out.println("its first students");
	}
	Students(int data){
		this();
		System.out.println("its students name is "+data);
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students obj = new Students(5);
	}

}
