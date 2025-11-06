package Day14.DSA;

public class Stack {
	int[] stack = new int[5];
	int top = -1;

	void push(int data) {
		if (top == stack.length - 1) {
			System.out.println("Stack os full yo cant insert");
			return;
		}
		top++;
		stack[top] = data;
	}

	void peek() {
		if (top == -1) {
			System.out.println("Stsck is empty");
			return;
		}
		System.out.println(stack[top]);
	}

	void pop() {
		if (top == -1) {
			System.out.println("Stsck is empty");
			return;
		}
		System.out.println("pop item is : " + stack[top]);
		top--;
	}

	void display() {
		if (top == -1) {
			System.out.println("Stsck is empty");
			return;
		}
		for (int i = 0; i <= top; i++) {
			System.out.println(stack[i]);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack s = new Stack();
		s.push(10);
		s.push(20);
		s.push(30);
		s.display(); // 30, 20, 10
		s.pop();
		s.display(); // 20, 10
	}

}
