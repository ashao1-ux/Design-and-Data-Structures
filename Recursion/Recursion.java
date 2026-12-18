import java.util.ArrayList;

public class Recursion {

	// Prints the value of every node in the singly linked list with the given head,
	// but in reverse
	public static void printListInReverse(ListNode head) {
		if (head == null) {
			return;
		}
		printListInReverse(head.getNext());
		System.out.println(head.getValue());
	}

	// For the given 2D array of Strings, replaces the String at index[r][c]
	// with "infected" unless the String is "vaccinated";
	// also, any Strings they are orthogonally adjacent to
	// that are not "vaccinated" will also be infected, and any adjacent to
	// them as well etc.
	// Infecting someone who is already infected has no effect
	// Trying to infect outside the confines of the grid also has no effect
	// Precondition: grid has no null entries
	public static void infect(String[][] grid, int r, int c) {
		if (r >= 0 && c >= 0 && r < grid.length && c < grid[r].length) {
			if (grid[r][c].equals("infected") || grid[r][c].equals("vaccinated")){
				return;
			} else { 
				grid[r][c] = "infected";
			} 
			infect(grid, r - 1, c);
			infect(grid, r, c - 1);
			infect(grid, r + 1, c);
			infect(grid, r, c + 1);
		}
	}

	// How many subsets are there of the numbers 1...n
	// that don't contain any consecutive integers?
	// e.g. for n = 4, the subsets are {}, {1}, {2}, {3}, {4},
	// {1, 3}, {1, 4}, {2, 4}
	// The other subsets of 1,2,3,4 that DO contain consecutive integers are
	// {1,2}, {2,3}, {3,4}, {1,2,3}, {1,2,4}, {1,3,4}, {1,2,3,4}
	// Precondition: n > 0
	public static long countNonConsecutiveSubsets(int n) {
		if (n <= 2) {
			return n + 1;
		}
		return countNonConsecutiveSubsets(n-2) + countNonConsecutiveSubsets(n-1);
	}

	// A kid at the bottom of the stairs can jump up 1, 2, or 3 stairs at a time.
	// How many different ways can they jump up n stairs?
	// Jumping 1-1-2 is considered different than jumping 1-2-1
	// Precondition: n > 0
	public static long countWaysToJumpUpStairs(int n) {
		if (n == 1) {
			return 1;
		} else if (n == 2) {
			return 2;
		} else if (n == 3) {
			return 4;
		}
		return countWaysToJumpUpStairs(n-1) + countWaysToJumpUpStairs(n-2) + countWaysToJumpUpStairs(n-3);
	}

	// Everything above this line does NOT require a recursive helper method
	// ----------------------------------
	// Everything below this line requires a recursive helper method
	// Any recursive helper method you write MUST have a comment describing:
	// 1) what the helper method does/returns
	// 2) your description must include role of each parameter in the helper method

	// Prints all the subsets of str on separate lines
	// You may assume that str has no repeated characters
	// For example, subsets("abc") would print out "", "a", "b", "c", "ab", "ac",
	// "bc", "abc"
	// Order is your choice
	public static void printSubsets(String str) {
		subsets("", str);
	}
	// Prints all subsets of a string with the prefix attached 
	public static void subsets(String prefix, String str) {
		if (str.length() < 1) {
			System.out.println(prefix + str);
			return;
		}
		subsets(prefix, str.substring(1));
		subsets(prefix + str.substring(0, 1), str.substring(1));
	}

	// List contains a single String to start.
	// Prints all the permutations of str on separate lines
	// You may assume that str has no repeated characters
	// For example, permute("abc") could print out "abc", "acb", "bac", "bca",
	// "cab", "cba"
	// Order is your choice
	public static void printPermutations(String str) {
		permutations("", str);
		
	}

	// Prints all permutations of a string with a fixed prefix attatched
	public static void permutations(String prefix, String str) {
		if (str.length() < 2) {
			System.out.println(prefix + str);
			return;
		}
		for (int i = 0; i < str.length(); i++) {
			permutations(prefix + str.substring(i, i + 1), str.substring(0, i) + str.substring(i + 1));
		}
	}

	// Performs a mergeSort on the given array of ints
	// Precondition: you may assume there are NO duplicates!!!
	public static void mergeSort(int[] ints) {
		mergeSort(ints, 0, ints.length-1);
	}

	// sorts the start to end part of a given array
	public static void mergeSort(int[] ints, int start, int end) {
		if (start >= end) {
			return;
		}
		int mid = (start + end) / 2;
		mergeSort(ints, start, mid);
		mergeSort(ints, mid + 1, end);
		merge(ints, start, mid, end);
	}

	// Merges two sorted arrays into one sorted array
	public static void merge(int[] ints, int start, int mid, int end) {
		int[] arr = new int[end - start + 1];
		int left = start;
		int right = mid + 1;
		for (int i = 0; i < end - start + 1; i++) {
			if (left > mid && right <= end) {
				arr[i] = ints[right];
				right++;
			} else if (right > end && left <= mid) {
				arr[i] = ints[left];
				left++;
			} else if (ints[right] < ints[left]) {
				arr[i] = ints[right];
				right++;
			} else if (ints[right] > ints[left]) {
				arr[i] = ints[left];
				left++;
			}
		}
		for (int i = 0; i < arr.length; i++) {
			ints[start + i] = arr[i];
		}
	}
	// Performs a quickSort on the given array of ints
	// Use the middle element (index n/2) as the pivot
	// Precondition: you may assume there are NO duplicates!!!
	public static void quickSort(int[] ints) {
		quickSort(ints, 0, ints.length - 1);
	}
	
	//sorts the start to end part of the given array
	public static void quickSort(int[] ints, int start, int end) {
		if (start >= end) {
			return;
		}
		int index = pivot(ints, start, end);
		quickSort(ints, start, index - 1);
		quickSort(ints, index + 1, end);
	}

	// returns the index of the pivot after sorting ints smaller than pivot before pivot and ints larger than pivot after the pivot
	public static int pivot(int[] ints, int start, int end) {
		int pivot = (end - start) / 2 + start;
		int value = ints[pivot];
		swap(ints, pivot, end);
		int left = start;
		int right = end - 1;
		while (left <= right) {
			if (ints[left] < value) {
				left++;
			} else if (ints[right] > value) {
				right--;
			} else {
				swap(ints, left, right);
				left++;
				right--;
			}
		}
		swap(ints, left, end);
		return left;
	}

	// swaps the values at these two positions in a given array
	public static void swap(int[] ints, int one, int two) {
		int temp = ints[one];
		ints[one] = ints[two];
		ints[two] = temp;
	}

	// Prints a sequence of moves (one on each line)
	// to complete a Towers of Hanoi problem:
	// disks start on tower 0 and must end on tower 2.
	// The towers are number 0, 1, 2, and each move should be of
	// the form "1 -> 2", meaning "take the top disk of tower 1 and
	// put it on tower 2" etc.
	public static void solveHanoi(int startingDisks) {
		if (startingDisks < 1) {
			throw new IllegalArgumentException();
		}
		move(startingDisks, 0, 2);
	}

	// prints the moves for bringing certain number of disks from the start tower to the end tower
	public static void move(int disks, int start, int end) {
		if (disks < 2) {
			System.out.println(start + " -> " + end);
			return;
		}
		move(disks - 1, start, (3 - start - end));  
		System.out.println(start + " -> " + end);
		move(disks - 1, (3 - start - end), end);
	}

	// You are partaking in a scavenger hunt!
	// You've gotten a secret map to find many of the more difficult
	// items, but they are only available at VERY specific times at
	// specific places. You have an array, times[], that lists at which
	// MINUTE an item is available. Times is sorted in ascending order.
	// Items in the ScavHunt are worth varying numbers of points.
	// You also have an array, points[], same length as times[],
	// that lists how many points each of the corresponding items is worth.
	// Problem is: to get from one location to the other takes 5 minutes,
	// so if there is an item, for example, available at time 23 and another
	// at time 27, it's just not possible for you to make it to both: you'll
	// have to choose!
	// (but you COULD make it from a place at time 23 to another at time 28)
	// Write a method that returns the maximum POINTS you can get.
	// For example, if times = [3, 7, 9]
	// and points = [10, 15, 10]
	// Then the best possible result is getting the item at time 3 and the one at
	// time 9
	// for a total of 20 points, so it would return 20.
	public static int scavHunt(int[] times, int[] points) {
		return maxPoints(times, points, times.length - 1);

	}

	// returns the maximum points obtainable from time 0 until time at index
	public static int maxPoints(int[] times, int[] points, int index) {
		if (index < 0) {
			return 0;
		}
		int previous = -1;
		for (int i = index - 1; i >= 0; i--) {
			if (times[index] - times[i] >= 5) {
				previous = i;
				break;
			}
		}
		int caseOne = maxPoints(times, points, index - 1);
		int caseTwo = maxPoints(times, points, previous) + points[index];
		if (caseOne > caseTwo) {
			return caseOne;
		} else {
			return caseTwo;
		}
	}

}
