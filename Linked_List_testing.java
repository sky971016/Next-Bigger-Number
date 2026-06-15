package linked_List_Test;

public class Linked_List_testing {
	public static void main(String[] args) {
		LinkedList list = new LinkedList();
		LinkedList left = new LinkedList();
		LinkedList right = new LinkedList();
		int pivot = 0;
		int pos = 0;
		int substitude = 0;
		
		list = list.storeNumber(848459521);
		pos = list.findPivot();
		left = list.split(pos);
		right = list;
		System.out.println("Left: ");
		left.printNextBiggerNumber();
		System.out.println("Right: ");
		right.printNextBiggerNumber();
		pivot = left.getPosData(0);
		System.out.println("Pivot: " + pivot);
		left.remove(0);
		substitude = right.getSubstitude(pivot);
		System.out.println("substitude: " + substitude);
		right.remove(right.getDigit(substitude));
		left.addStart(substitude);
		right.addStart(pivot);
		right.printNextBiggerNumber();
		Node n = right.getNode(0);
		n = right.mergesort(n);
		//right.mergesort(n);
		/*if(right.getLength() != 1)
			right.addStart(n.getData());*/
		right.printNextBiggerNumber();
		list = right.combine(left);
		list.printNextBiggerNumber();
	}
}
