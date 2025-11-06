package Day8;

class Parent {
	void m1() {
		System.out.println(" have land");
	}
}

class Child extends Parent {
	void m2() {
		System.out.println("Child only need to study");
	}
}

public class InheritanceP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.m1();
		obj.m2();
	}

}
