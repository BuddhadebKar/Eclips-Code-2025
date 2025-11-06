package Day9;

abstract class P{
	abstract void m1();
	void m2() {
		System.out.println("m2 method feom abstract clasffs");
	}
}

class B extends P{
	void m1() {
		System.out.println("Abstact meyhod for B class");
	}
}
public class AbstactP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		P obj = new B();
		obj.m1();
		obj.m2();
	}

}
