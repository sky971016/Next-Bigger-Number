package linked_List_Test;

public class Node {
	/*pointer to the next node of this linked list*/
	private Node next = null;
	/* data of this node*/
	private int data;
	
	public Node getNext() {
		return next;
	}
	
	public void setNext(Node newNode) {
		next = newNode;
	}
	
	/* get node's data*/
	public int getData() {
		return data;
	}
	
	
	/* Change node's data*/
	public void setData(int newData) {
		data = newData;
	}
	
	
	/* Constructor, initializes note's data*/
	public Node(int newData) {
		data = newData;
	}
}
