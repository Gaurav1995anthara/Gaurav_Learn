package collections_java;

public class Queue_using_LinkedList {

	public static Node front;
	public static Node rear;
	
	public class Node{
	int data;
	Node next;
	
	Node(int data){
		this.data = data;
		this.next = null;
	}
	
	}
	
	public boolean isEmpty() {
		
		if(front == null && rear == null) {
			return true;
		}else {
			return false;
		}
	}
	
	public void add(int data) {
		Node node = new Node(data);
		if(isEmpty()) {
			front = rear = node;
			return;
		}
		
		rear.next = node;
		rear = node;		
	}
	
	public int remove() {
		
		if(isEmpty()) {
			return -1;
		}
		
		int head = front.data;
		if(front == rear) {
			rear = null;
		}
		front = front.next;
		return head;
	}
	
	public int peek() {
		
		if(isEmpty()) {
			return -1;
		}
		
		int head = front.data;
		return head;
	}
	
	public void display() {
		
		while(!isEmpty()) {
			System.out.println(peek());
			remove();
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Queue_using_LinkedList q = new Queue_using_LinkedList();
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		q.add(50);
		
		q.display();
	}

}
