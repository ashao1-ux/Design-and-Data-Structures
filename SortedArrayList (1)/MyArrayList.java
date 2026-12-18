/* See ArrayList documentation here:
 * http://docs.oracle.com/javase/7/docs/api/java/util/ArrayList.html
 */

/*
 * Your indexed functions should throw IndexOutOfBoundsException if index is invalid!
 */

public class MyArrayList<E> {

	/* Internal Object counter */
	protected int objectCount;

	/* Internal Object array */
	protected E[] internalArray;

	/* Constructor: Create it with whatever capacity you want? */
	@SuppressWarnings("unchecked")
	public MyArrayList() {
		this.internalArray = (E[]) new Object[100];
	}

	/* Constructor with initial capacity */
	@SuppressWarnings("unchecked")
	public MyArrayList(int initialCapacity) {
		this.internalArray = (E[]) new Object[initialCapacity];
	}

	// O(1)
	public int indexOf(E obj) {
		for (int i = 0; i < objectCount; i++) {
			if (obj == null && internalArray[i] == null) {
				return i;
			} else if (obj != null && internalArray[i] != null && internalArray[i].equals(obj)) {
				return i;
			}
		}
		return -1;
	}

	/* Return the number of active slots in the array list */
	// O(1)
	public int size() {
		/* ---- YOUR CODE HERE ---- */
		return objectCount;
	}

	/* Are there zero objects in the array list? */
	// O(1)
	public boolean isEmpty() {
		/* ---- YOUR CODE HERE ---- */
		return objectCount == 0;
	}

	/* Get the index-th object in the list. */
	// O(1)
	public E get(int index) {
		/* ---- YOUR CODE HERE ---- */
		if (index >= objectCount || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		return internalArray[index];
	}

	/* Replace the object at index with obj. returns object that was replaced. */
	// O(1)
	public E set(int index, E obj) {
		/* ---- YOUR CODE HERE ---- */
		if (index >= objectCount || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		E original = internalArray[index];
		internalArray[index] = obj;
		return original;
	}

	/*
	 * Returns true if this list contains an element equal to obj;
	 * otherwise returns false.
	 */
	// O(1)
	public boolean contains(E obj) {
		/* ---- YOUR CODE HERE ---- */
		for (int i = 0; i < objectCount; i++) {
			if (obj == null && internalArray[i] == null) {
				return true;
			} else if (obj != null && internalArray[i] != null && internalArray[i].equals(obj)) {
				return true;
			}
		}
		return false;
	}

	/* Insert an object at index */
	// O(n - i)
	@SuppressWarnings("unchecked")
	public void add(int index, E obj) {
		/* ---- YOUR CODE HERE ---- */
		if (index > objectCount || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		if (objectCount < internalArray.length) {
			for (int i = objectCount; i > index; i--) {
				internalArray[i] = internalArray[i - 1];
			}
			internalArray[index] = obj;
			objectCount++;
			return;
		}
		objectCount++;
		E[] newArr = (E[]) new Object[objectCount * 2];
		for (int i = 0; i < index; i++) {
			newArr[i] = internalArray[i];
		}
		newArr[index] = obj;
		for (int i = index; i < objectCount - 1; i++) {
			newArr[i + 1] = internalArray[i];
		}
		internalArray = newArr;
	}

	/* Add an object to the end of the list; returns true */
	// O(1) on avg
	@SuppressWarnings("unchecked")
	public boolean add(E obj) {
		/* ---- YOUR CODE HERE ---- */
		objectCount++;
		if (objectCount <= internalArray.length) {
			internalArray[objectCount - 1] = obj;
			return true;
		}
		E[] newArr = (E[]) new Object[objectCount * 2];
		for (int i = 0; i < objectCount - 1; i++) {
			newArr[i] = internalArray[i];
		}
		newArr[objectCount - 1] = obj;
		internalArray = newArr;
		return true;
	}

	/* Remove the object at index and shift. Returns removed object. */
	// O(n)
	public E remove(int index) {
		/* ---- YOUR CODE HERE ---- */
		if (index >= objectCount || index < 0) {
			throw new IndexOutOfBoundsException();
		}
		objectCount--;
		;
		E removed = internalArray[index];
		for (int i = index; i < objectCount; i++) {
			E temp = internalArray[i + 1];
			internalArray[i] = temp;
		}
		return removed;

	}

	/*
	 * Removes the first occurrence of the specified element from this list,
	 * if it is present. If the list does not contain the element, it is unchanged.
	 * More formally, removes the element with the lowest index i such that
	 * (o==null ? get(i)==null : o.equals(get(i))) (if such an element exists).
	 * Returns true if this list contained the specified element (or equivalently,
	 * if this list changed as a result of the call).
	 */
	public boolean remove(E obj) {
		/* ---- YOUR CODE HERE ---- */
		// O(n)
		for (int i = 0; i < objectCount; i++) {
			if (obj == null && internalArray[i] == null) {
				objectCount--;
				for (int j = i; j < objectCount; j++) {
					E temp = internalArray[j + 1];
					internalArray[j] = temp;
				}
				return true;
			} else if (obj != null && internalArray[i] != null && internalArray[i].equals(obj)) {
				objectCount--;
				for (int j = i; j < objectCount; j++) {
					E temp = internalArray[j + 1];
					internalArray[j] = temp;
				}
				return true;
			}
		}
		return false;
	}

	public void removeAll(E obj) {
		MyArrayList<E> newArr = new MyArrayList<>(objectCount);
		for (int i = 0; i < objectCount; i++) {
			if (!internalArray[i].equals(obj)) {
				newArr.add(internalArray[i]);
			}
		}
		clear();
		for (int i = 0; i < objectCount; i++) {
			internalArray[i] = newArr.get(i);
		}
	}

	/*
	 * For testing; your string should output as "[X, X, X, X, ...]" where X, X, X,
	 * X, ... are the elements in the ArrayList.
	 * If the array is empty, it should return "[]". If there is one element, "[X]",
	 * etc.
	 * Elements are separated by a comma and a space.
	 */
	// Array of chars
	public String toString() {
		/* ---- YOUR CODE HERE ---- */
		StringBuilder str = new StringBuilder("[");
		if (objectCount > 0) {
			str.append(internalArray[0]);
		}
		for (int i = 1; i < objectCount; i++) {
			str.append(", ");
			str.append(internalArray[i]);
		}
		str.append("]");
		return str.toString();
	}

	public void clear() {
		objectCount = 0;
	}
}