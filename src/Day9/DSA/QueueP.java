package Day9.DSA;

import java.util.Scanner;

public class QueueP {

	int[] queue = new int[5];
	int fornt = 0, rear = 0;

	void enQueue(Scanner sc) {
		System.out.println("Enter data : ");
		int data = sc.nextInt();

		if (((rear + 1) % queue.length) == fornt) {
			System.out.println("Queue is full : ");
		}
		if (fornt == -1 && rear == -1) {
			fornt = rear = 0;
			queue[rear] = data;
		}

		else {
			rear = ((rear + 1) % queue.length);
			queue[rear] = data;
		}
	}

	void deQueue() {
		if (fornt == -1) {
			System.out.println("Queue is empty!");
		}
		System.out.println("Dequeue item is : " + queue[fornt]);
		if (fornt == rear) { 
			fornt = rear = -1;
		} else {
			fornt = (fornt + 1) % queue.length;
		}
	}

	void peek() {
		if (fornt == -1) {
			System.out.println("Queue is empty!");
		} else {
			System.out.println("Dequeue item is : " + queue[fornt]);
		}
	}

	void isEmpty() {
		if (fornt == -1) {
			System.out.println("Queue is empty!");
		} else {
			System.out.println("Queue is FUll!");
		}
	}

	void display() {
		if (fornt == -1) {
			System.out.println("Queue is empty!");
		} else {
			int i = fornt;
			while (true) {
				System.out.println(queue[i]);
				if (i == rear) {
					break;
				}
				i = (i + 1) % queue.length;
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		QueueP obj = new QueueP();
		while (true) {
			System.out.println(
					"Enteryour choise :\t1.Enqueue.\t2.Dequeue.\t3.Peek.\t4.IsEmpty/IsFull\t5.Display\t6.Exit");
			int choise = sc.nextInt();

			switch (choise) {
			case 1:
				obj.enQueue(sc);
				break;
			case 2:
				obj.deQueue();
				break;
			case 3:
				obj.peek();
				break;
			case 4:
				obj.isEmpty();
				break;
			case 5:
				obj.display();
				break;
			case 6:
				System.exit(0);
				break;
			default:
				System.out.println("Invaild!");
				break;
			}
		}
	}

}
