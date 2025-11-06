package Day9;

interface Animal{
	void sound();
}
class A implements Animal{
	public void sound() {
		System.out.println("Dog barks");
		}
}

public class InterfaceP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal obj = new A();
		obj.sound();
	}

}
