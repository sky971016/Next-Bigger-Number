package linked_List_Test;

public class LinkedList {
	/* Pointer to list head*/
	private Node head = null;
	
	/* Add new note at the first of the list.*/
	public LinkedList addStart(int newData) {
		Node newNode = new Node(newData);
		newNode.setNext(head);
		head = newNode;
		return this;
	}
	
	
	/* Print out the hole list starting from the head.*/
	public void printList() {
		Node tmpNode = head;
		while(tmpNode != null) {
			System.out.println(tmpNode.getData());
			tmpNode = tmpNode.getNext();
		}
	}
	
	/* Check size of linked list.*/
	public int getLength() {
		Node tmpNode = head;
		int size = 0;
		while(tmpNode != null) {
			size++;
			tmpNode = tmpNode.getNext();
		}
		return size;
	}
	
	public int getBiggestNode() {
		Node tmpNode = head;
		int a = 0;
		while(tmpNode != null) {
			if(tmpNode.getData() > a) {
				a = tmpNode.getData();
			}
			tmpNode = tmpNode.getNext();
		}
		return a;
	}
	/* insert node at position p.*/
	public LinkedList insertNode(int pos, int newData) {
		if(pos == 0) {
			addStart(newData);			
		}
		else {
			Node n = new Node(newData);
			Node tmpNode = head;
			
			for(int i = 1; i < pos; i++) {
				tmpNode = tmpNode.getNext();
			}
			n.setNext(tmpNode.getNext());
			tmpNode.setNext(n);
		}
		return this;
	}
	
	/* remove node from position p.*/
	public LinkedList remove(int pos) {
		if(pos == 0) {
			head = head.getNext();
		}
		else {
			Node tmpnode = head;
			for (int i = 1; i < pos; i++) {
				tmpnode = tmpnode.getNext();
			}
			tmpnode.setNext(tmpnode.getNext().getNext());
			
		}
		return this;
	}
	/* find the smallest digit that iss bigger than the pivot.*/
	public int getSubstitude(int pivot) {
		int sub = 0;
		boolean a = false;
		Node tmpnode = head;
		while(tmpnode.getNext()!= null) {
			if(tmpnode.getData() == 0) a = true;
			if(tmpnode.getData() > pivot) {
				if(sub == 0) {
					sub = tmpnode.getData();
				}
				else {
					if(sub > tmpnode.getData()) {
						sub = tmpnode.getData();
					}
				}
			}
			tmpnode = tmpnode.getNext();
		}
		if(sub == 0 && a == false) {
			sub = this.getBiggestNode();
		}
		return sub;
	}
	// get position of digit in list.
	public int getDigit(int sub) {
		Node tmpnode = head;
		int i = 0;
		while(tmpnode.getNext()!= null) {
			if(sub == tmpnode.getData()) {
				break;
			}
			i++;
			tmpnode = tmpnode.getNext();
		}
		return i;
	}
	
	/* get data in pos*/
	public int getPosData(int pos) {
		if(pos == 0) {
			return head.getData();
		}
		else {
			Node tmpnode = head;
			for (int i = 1; i < pos; i++) {
				tmpnode = tmpnode.getNext();
			}
			return tmpnode.getData();
			
		}
	}
	public Node getNode(int pos) {
		if(pos == 0)return head;
		
		Node tmpnode = head;
		for (int i = 1; i < pos; i++) {
			tmpnode = tmpnode.getNext();
		}
		return tmpnode;
	}
	
	/*split list into two*/
	public LinkedList split(int pos) {
		Node tmpnode = head;
		for(int i = 0; i < pos; i++) {
			tmpnode = tmpnode.getNext();
		}
		LinkedList newlist = new LinkedList(tmpnode.getNext());
		tmpnode.setNext(null);
		return newlist;
	}
	
	/* Combine two list into one.*/
	public LinkedList combine(LinkedList list) {
		Node tmpnode = head;
		int length = this.getLength();
		for(int i = 0; i < length-1; i++) {
			tmpnode = tmpnode.getNext();
		}
		tmpnode.setNext(list.head);
		return this;
	}
	/*swap two nodes in the list*/
	public void swap(Node a, Node b) {
		int i = a.getData();
		a.setData(b.getData());
		b.setData(i);
	}
	
	// Most important part of merge sort.
	public Node sort(Node left, Node right) {
		Node tmpnode = null;
		if(left == null) return right;
		if(right == null) return left;
		
		if(left.getData() >= right.getData()) {
			tmpnode = left;
			tmpnode.setNext(sort(left.getNext(), right));
		}
		else {
			tmpnode = right;
			tmpnode.setNext(sort(left, right.getNext() ));
		}
		
		return tmpnode;
	}
	//return the middle node of the list.
	public Node getMiddle(Node n)
    {
        // Base case
        if (n == null)
            return n;
        Node fastptr = n.getNext();
        Node slowptr = n;

        // Move fastptr by two and slow ptr by one
        // Finally slowptr will point to middle node
        while (fastptr != null) {
            fastptr = fastptr.getNext();
            if (fastptr != null) {
                slowptr = slowptr.getNext();
                fastptr = fastptr.getNext();
            }
        }
        
        return slowptr;
    }
	/* sort list from big to small*/
	public Node mergesort(Node  n) {
		if(n == null || n.getNext() == null)return n;
		
		
		Node middleNode = getMiddle(n);
		Node nextOfMiddle = middleNode.getNext();
		middleNode.setNext(null);
		
		Node right = mergesort(nextOfMiddle);
		Node left = mergesort(n);
		
		
		Node sortedList = sort(left, right);
		
		return sortedList;
		
	}
	// store number by digit. ex. 520 will be store as 0,2,5.
	public LinkedList storeNumber(int num) {
		addStart(num%10);
		num /= 10;
		int i = 1;
		while(num > 0) {
			insertNode(i, num%10);
			num = num / 10;
			i++;
		}
		return this;
	}
	
	public int findPivot() {
		//int pivot = 0;
		//System.out.println("Finding");
		Node tmpnode = head;
		int i = 0;
		while(tmpnode.getNext() != null) {
			if(tmpnode.getData() > tmpnode.getNext().getData()) {
				break;
			}
			tmpnode = tmpnode.getNext();
			i++;
		}
		return i;
	}
	
	public void printNextBiggerNumber() {
		//System.out.println("ok!");
		Node tmpNode = head;
		int i = 1;
		int sum = 0;
		while(tmpNode != null) {
			sum += i*tmpNode.getData();
			tmpNode = tmpNode.getNext();
			i *= 10;
		}
		System.out.println(sum);
	}
	/*Constructor*/
	public LinkedList() {
		head = null;
	}
	
	public LinkedList(Node newNode) {
		head = newNode;
	}
	
	
	
}
