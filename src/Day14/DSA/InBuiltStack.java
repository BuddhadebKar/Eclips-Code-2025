package Day14.DSA;

import java.util.Stack;

public class InBuiltStack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Stack<Integer> s = new Stack<>();
		s.push(10);
		s.push(20);
		s.push(30);
		 System.out.println("Top element: " + s.peek()); // 30
		 s.pop();
		 System.out.println("After pop: " + s.peek()); // 20
	}

}
