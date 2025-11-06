package Day8;


class Animal{
	void eat() {
		System.out.println("Every animal eat");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("Dog can bark");
	}
}

public class InheritanceP2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dog obj = new Dog();
		obj.eat();
		obj.bark();
	}

}
