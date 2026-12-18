// Implements a BST with BinaryNode nodes

import java.util.Arrays;

public class MyBST<E extends Comparable<E>> {
	
	private BinaryNode<E> root;  // holds the root of this BST

	// Constructor: creates an empty BST.
	public MyBST() {
		root = null;
	}
	
	//binary node
	public BinaryNode<E> getRoot() {
		return root;
	}
	
	public int getHeight() {
		return root.getHeight();
	}

	// Returns true if this BST contains value; otherwise returns false.
	public boolean contains(E value) {

		for (BinaryNode current = root; current != null;) {

			if (current.getValue().compareTo(value) > 0) {
				current = current.getLeft();

			} else if (current.getValue().compareTo(value) < 0) {
				current = current.getRight();

			} else {
				return true;
			}

		}

		return false;
	}

	// Adds value to this BST, unless this tree already holds value.
	// Returns true if value has been added; otherwise returns false.
	public boolean add(E value) {
		
		if (contains(value)) {
			return false;
		}

		if (root == null) {
			BinaryNode node = new BinaryNode<E>(value);
			root = node;
			return true;
		}

		for (BinaryNode current = root; current != null;) {

			if (current.getValue().compareTo(value) < 0) {

				if (!current.hasRight()) {
					BinaryNode node = new BinaryNode<E>(value);
					current.setRight(node);
					return true;

				}
				current = current.getRight();

			} else {
				if (!current.hasLeft()) {
					BinaryNode node = new BinaryNode<E>(value);
					current.setLeft(node);
					return true;
				}
				current = current.getLeft();
			
			}
		}

		return false;

	}

	// Removes value from this BST.  Returns true if value has been
	// found and removed; otherwise returns false.
	// If removing a node with two children: replace it with the
	// largest node in the left subtree
	public boolean remove(E value) {

		if (!contains(value) || root == null) {
			return false;
		}

		
		// get to the removed node
		BinaryNode current = root;
		while (current.hasLeft() || current.hasRight()) {

			if (current.getValue().compareTo(value) > 0) {
				current = current.getLeft();

			} else if (current.getValue().compareTo(value) < 0) {
				current = current.getRight();

			} else {
				break;
			}

		}
		
		BinaryNode parent = current.getParent();
		BinaryNode leftChild = current.getLeft();
		BinaryNode rightChild = current.getRight();

		//current has no children
		if (current.isLeaf() && parent != null) {

			if (current == parent.getLeft()) {
				parent.setLeft(null);
				return true;

			} else {
				parent.setRight(null);
				return true;

			}

		} else if (current.isLeaf() && parent == null) {
			//remove root?
			current = null;
			return true;

		}

		//current has one child
		if ((!current.hasLeft() || !current.hasRight())) {

			//root
			if (parent == null) {
				if (current.hasLeft()) {
					root = leftChild;
					return true;

				} else {
					root = rightChild;
					return true;
				}
				
		
			}
			
			//non root
			if (current.hasLeft()) {
				parent.setRight(rightChild);
				return true;

			} else {
				parent.setLeft(leftChild);
				return true;

			}
		}

		//current has two children
		if (current.hasLeft() && current.hasRight()) {
			//find the heir

			BinaryNode max = current.getLeft();
			while (current.hasRight()) {
				current = current.getRight();

			}
			BinaryNode newParent = current.getParent();

			

			//disown heir


		}
		

		// if (current.equals(parent.getRight())) {
		// 	parent.setRight(child);
		// 	child.setLeft(current.getLeft());

		// } else {
		// 	parent.setLeft(child);
		// 	child.setLeft(current.getLeft());

		// }

		return true;

	}

	
	// Returns the minimum in the tree
	public E min() {
		BinaryNode current = root;

		while (current.getLeft() != null) {
			current = current.getLeft();
		}

		return (E) current.getValue();
	}
	
	// Returns the maximum in the tree.
	public E max() {
		BinaryNode current = root;

		while (current.getRight() != null) {
			current = current.getRight();
		}
		
		return (E) current.getValue();
	}

	// Returns a bracket-surrounded, comma separated list of the contents of the nodes, in order
	// e.g. [Apple, Cranberry, Durian, Mango]
	public String toString() {

		BinaryNode current = root;
		return helper("[", current) + "]";
		
	}

	public String helper(String progress, BinaryNode current) {

		if (current.hasLeft()) {
			helper(progress + ", " + current.getValue(), current.getLeft());
			progress += current;
		}

		if (current.hasRight()) {
			helper(progress + ", " + current.getValue(), current.getRight());
			progress += current;
		}
		
		return progress;
	}


}
