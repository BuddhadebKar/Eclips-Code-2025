package Day7.DSA;

import java.util.Scanner;

class Node{
	int data;
	Node next;
	Node(int data){
		this.data = data;
		this.next = null;
	}
}

public class LinkedList {
	static Node head ;
	
	
	static void create(Scanner sc) {
		System.out.println("Enter your data: ");
		int data = sc.nextInt();
		Node newNode = new Node(data);
		
		if(head == null) {
			head = newNode;
		}
		else {
			Node currentNode = head;
			while(currentNode.next!=null) {
				currentNode = currentNode.next;
			}
			currentNode.next = newNode;
			
		}
		
	}
	
	static void display() {
		if(head == null) {
			System.out.println("Linkedlist does not exists");
		}
		else {
			Node temp = head;
			while(temp!=null) {
				System.out.println(temp.data);
				temp = temp.next;
			}
		}
		
	}
	
	
	static void reverse() {
		if(head == null) {
			System.out.println("Linkedlist does not exists");
		}
		else if(head.next == null) {
			System.out.println(head.data);
		}
		else {
			Node current=head,nextNode= null,prev = null;
			while(current!=null) {
				nextNode = current.next;
				current.next = prev;
				prev = current;
				current = nextNode;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("Enter your choise: 1.Create 2.Display  3.Exit  4.Reverse");
			int choise = sc.nextInt();

			switch(choise) {
			case 1: create(sc);
					break;
			case 2: display();
					break;
			case 3: System.exit(0);
					break;
			case 4: reverse();
					break;
			default: 
				System.out.println("invalid!");
				break;
			}
		}
	}

}
