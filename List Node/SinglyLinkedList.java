// Implements a singly-linked list.
//4 edge
//will this work with nothing in list
//will this work if I have exactly one thing
//will this work if i am messing the beginning or end of the list
//get(i) = O(i)
//set(i) = O(i)
//add(i, obj) = O(i)
//add(obj) = O(1)
//size() = O(n) (in reality O(1))
//remove(i) = O(i)
//remove(obj) = best O(1) worse O(n)

public class SinglyLinkedList<E> {
	private ListNode<E> head;
	private ListNode<E> tail;

	// Constructor: creates an empty list
	public SinglyLinkedList() {
	}

	// Constructor: creates a list that contains
	// all elements from the array values, in the same order
	public SinglyLinkedList(E[] values) {
		if (values != null && values.length != 0) {
			head = new ListNode<E>(values[0]);
			ListNode<E> currentNode = head;
			for (int i = 1; i < values.length; i++) {
				ListNode<E> nextNode = new ListNode<E>(values[i]);
				currentNode.setNext(nextNode);
				currentNode = currentNode.getNext();
			}
			tail = currentNode;
		}

	}

	public ListNode<E> getHead() {
		return head;
	}

	public ListNode<E> getTail() {
		return tail;
	}

	// Returns true if this list is empty; otherwise returns false.
	public boolean isEmpty() {
		return head == null;
	}

	// Returns the number of elements in this list.
	public int size() {

		int nodeCount = 0;
		for (ListNode<E> currentNode = head; currentNode != null; currentNode = currentNode.getNext()) {
			nodeCount++;
		}
		return nodeCount;
	}

	// Returns true if this list contains an element equal to obj;
	// otherwise returns false.
	public boolean contains(E obj) {
		return indexOf(obj) != -1;
	}

	// Returns the index of the first element in equal to obj;
	// if not found, returns -1.
	public int indexOf(E obj) {
		
		int index = 0;
		for (ListNode<E> currentNode = head; currentNode != null; currentNode = currentNode.getNext()) {
			if ((currentNode.getValue() == null && obj == null) || ((currentNode.getValue()!= null && obj != null) && currentNode.getValue().equals(obj))) {
				return index;
			}
			index++;
		}
		return -1;
	}

	// Adds obj to this collection. Returns true if successful;
	// otherwise returns false.
	public boolean add(E obj) {
		ListNode<E> newNode = new ListNode<E>(obj);
		if (head == null) {
			head = newNode;
			tail = head;
			return true;
		} 
		tail.setNext(newNode);
		tail = newNode;
		return true;
	}

	// Removes the first element that is equal to obj, if any.
	// Returns true if successful; otherwise returns false.
	public boolean remove(E obj) { //O(n) best, O(1) worst
		if (head == null) {
			return false;
		}
		int i = indexOf(obj);
		if (i == -1) {
			return false;
		} else {
			remove(i);
			return true;
		}
		
	}

	// Returns the i-th element.
	public E get(int i) {
		if (i >= size() || i < 0) {
			throw new IndexOutOfBoundsException();
		}
		return getNode(i).getValue();
	}

	public ListNode<E> getNode(int i) {
		if (i >= size() || i < 0) {
			throw new IndexOutOfBoundsException();
		}
		ListNode<E> currentNode = head;
		for (int j = 0; j < i; j++) {
			currentNode = currentNode.getNext();
		}
		return currentNode;
	}

	// Replaces the i-th element with obj and returns the old value.
	public E set(int i, E obj) {
		if (i >= size() || i < 0) {
			throw new IndexOutOfBoundsException();
		}
		ListNode<E> currentNode = getNode(i);
		E oldVal = currentNode.getValue();
		currentNode.setValue(obj);
		return oldVal;

	}

	// Inserts obj to become the i-th element. Increments the size
	// of the list by one.
	public void add(int i, E obj) {
		int count = size();
		if (i > count || i < 0) {
			throw new IndexOutOfBoundsException();
		}

		if (i == count) {
			add(obj);
			return;
		}

		ListNode<E> newNode = new ListNode<E>(obj);
		if (i == 0) {
			newNode.setNext(head);
			head = newNode;
			return;
		}

		ListNode <E> current = getNode(i - 1);
		ListNode<E> next = current.getNext();
		current.setNext(newNode);
		newNode.setNext(next);
	}

	// Removes the i-th element and returns its value.
	// Decrements the size of the list by one.
	public E remove(int i) {
		int count = size();
		if (i >= count || i < 0) {
			throw new IndexOutOfBoundsException();
		}
		if (i == 0) {
			ListNode<E> removed = head;
			head = head.getNext();
			if (head == null) {
				tail = null;
			}
			return removed.getValue();
		}
		ListNode<E> current = getNode(i - 1);
		ListNode<E> next = current.getNext().getNext();
		ListNode<E> removed = current.getNext();
		current.setNext(next);
		if (i == count - 1) {
			tail = current;
		}
		return removed.getValue();

	}

	// Returns a string representation of this list exactly like that for
	// MyArrayList.

	public String toString() {
		StringBuilder str = new StringBuilder("[");
		if (head == null) {
			str.append("]");
			return str.toString();
		} else {
			str.append(head.getValue());
		}
		for (ListNode<E> currentNode = head.getNext(); currentNode != null; currentNode = currentNode.getNext()) {
			str.append(", " + currentNode.getValue());
		}
		str.append("]");
		return str.toString();
	}
}
