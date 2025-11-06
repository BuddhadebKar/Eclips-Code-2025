package Day8;

public class EncapsulationP {
	private String name;
	private int age;
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return this.name;
	}
	
	public void setAge(int age) {
		if(age >= 0 && age <= 120) {
			this.age = age;
		}
		else {
			System.out.println("Age cant be negetive or higher then 120!");
		}
	}
	
	public int getAge() {
		return this.age;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulationP obj = new EncapsulationP();
		obj.setName("buddha");
		obj.setAge(20);
		
		System.out.println("Student name : "+obj.getName());
		System.out.println("Student age : "+obj.getAge());
	}

}
