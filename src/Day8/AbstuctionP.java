package Day8;

abstract class Birds{
	abstract void sound();
}
 class Eagle extends Birds{
	void sound() {
		System.out.println("Eagle make sound");
	}
}
 
 class Crow extends Birds{
	 void sound() {
		 System.out.println("Crow make sound");
	 }
 }

public class AbstuctionP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Birds obj = new Eagle();
		Birds obj2 = new Crow();
		obj.sound();
		obj2.sound();
	}

}
