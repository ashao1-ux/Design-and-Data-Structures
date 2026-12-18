import java.util.Arrays;

public class SortedArrayList<E extends Comparable<E>> extends MyArrayList<E>{

	@Override
	public boolean contains(E obj) {
		return Arrays.binarySearch(this.internalArray, obj) >= 0;
	}
	
	//May not contain more than one of the same object
	@Override
	public boolean add(E obj) {
		if (contains(obj)) {
			return false;
		}
		int index = -1 * Arrays.binarySearch(internalArray, obj) - 1;
		super.add(index, obj);
		return true;
	}
	
	@Override
	public boolean remove(E obj) {
		if (!contains(obj)) {
			return false;
		}
		int index = Arrays.binarySearch(internalArray, obj);
		super.remove(index);
		return true;
	}
	
	public E min() {
		return this.get(0);
	}
	
	public E max() {
		return this.get(this.size() - 1);
	}
}
