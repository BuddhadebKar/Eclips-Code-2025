package Day12.NonDSA;

class Vehicle{
	void run() {
		System.out.println("Every Vehicle definately run");
		}
}
class Car extends Vehicle{
	void speed() {
		System.out.println("Car have speed");
	}
}
public class InheritanceP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car obj = new Car();
		obj.speed();
		obj.run();
	}

}
