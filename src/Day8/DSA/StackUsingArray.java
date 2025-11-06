package Day8.DSA;

import java.util.Scanner;

public class StackUsingArray {

	int top = -1;
	int[] stack = new int[5];
	
	void push(Scanner sc) {
		System.out.println("Enter data: ");
		int data = sc.nextInt();
		
		if(top == stack.length - 1) {
			System.out.println("Stsck is full cant add more");
		}
		else {
			top++;
			stack[top] = data;
		}
	}
	
	
	void pop() {
		if(top == -1) {
			System.out.println("Stack is empty! cant use pop operation");
		}
		else {
			System.out.println("Pop item is : "+stack[top]);
			top--;
		}
	}
	
	
	void peek() {
		if(top == -1) {
			System.out.println("Stack is empty! cant use peek operation");
		}
		else {
			System.out.println("peek item is : "+stack[top]);
		}
	}
	
	void display() {
		if(top == -1) {
			System.out.println("Stack is empty! cant use pop operation");
		}
		else {
			 for (int i = top; i >= 0; i--) {
		            System.out.println(stack[i]);
		        }
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StackUsingArray obj = new StackUsingArray();
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter choise : 1.Push\t2.Pop\t3.Peek\t4.Display\t5.Exit");
			int choise = sc.nextInt();
			
			switch(choise) {
			case 1: obj.push(sc);
					break;
			case 2: obj.pop();
					break;
			case 3: obj.peek();
					break;
			case 4: obj.display();
					break;
			case 5: System.exit(0);
					break;
			default: System.out.println("Invalid!");
					break;
			}
		}
	}

}
