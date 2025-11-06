package Day13.DSA;

import java.util.Scanner;

class Node {
	int data;
	Node next;

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class LinkedListInsertEnd {
	Node head;
	
	void insertEnd(int data) {
		Node newNode = new Node(data);
		
		if(head == null) {
			head = newNode;
			 return;
		}
			Node temp = head;
			while(temp.next!=null) {
				temp = temp.next;
			}
			temp.next = newNode;
		}
	
	void DeletebyValue() {
		Scanner sc = new Scanner(System.in);
		display();
		System.out.println("Enter the value you want to delete: ");
		int choise = sc.nextInt();
		
		Node temp = head;
		Node prev = head;
		
		if(head.data == choise) {
			head = temp.next;
			display();
			return;
		}
		
		while(temp!=null) {
			if(temp.data == choise) {
				prev.next = temp.next;
				display();
				return;
			}
			prev = temp;
			temp = temp.next;
		}
	}
	
	void reverse() {
		Node current=head,next=null,prev=null;
		
		while(current!=null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;
		display();
	}
	
	
	void display() {
		Node temp = head;
		
		while(temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedListInsertEnd list = new LinkedListInsertEnd();
		list.insertEnd(10);
		list.insertEnd(20);
		list.insertEnd(30);
		//list.display();
		//list.DeletebyValue();
		list.reverse();
	}

}
