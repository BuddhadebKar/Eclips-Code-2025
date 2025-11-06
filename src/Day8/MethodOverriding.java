package Day8;

class Animal1{
	void sound() {
		System.out.println("Every animal make sound");
	}
}

class Cat extends Animal1{
    @Override
	void sound() {
		System.out.println("Dog make sound too");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Animal1 obj;
		obj = new Cat();
		obj.sound();
		obj = new Animal1(); 
		obj.sound();
	}

}
