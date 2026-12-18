import java.util.List;

public class RecursionTester {
    public static void main(String[] args) {
        TestInfect();
        TestPrintListInReverse();
        TestPrintPermutations();
        TestPrintSubsets();
        TestTowerOfHanoi();
        TestMergeSort();
        TestQuickSort();
        TestScavHunt();
        TestCountNonConsecutiveSubsets();
        TestCountWaysToJumpUpStairs();
    }

    public static void TestPrintListInReverse() {
        ListNode head = new ListNode("head");
        ListNode a = new ListNode("a");
        ListNode b = new ListNode("b");
        ListNode tail = new ListNode("tail");
        head.setNext(a);
        a.setNext(b);
        b.setNext(tail);
        Recursion.printListInReverse(head);
        ListNode c = new ListNode("c");
        Recursion.printListInReverse(c);
        Recursion.printListInReverse(null);
    }

    public static void TestCountNonConsecutiveSubsets() {
        System.out.println(Recursion.countNonConsecutiveSubsets(1));
        System.out.println(Recursion.countNonConsecutiveSubsets(4));
    }

    public static void TestCountWaysToJumpUpStairs () {
        System.out.println(Recursion.countWaysToJumpUpStairs(1));
        System.out.println(Recursion.countWaysToJumpUpStairs(2));
        System.out.println(Recursion.countWaysToJumpUpStairs(3));
        System.out.println(Recursion.countWaysToJumpUpStairs(4));
       
    }

    public static void TestInfect() {
        String [] [] infect = new String [5][5];
        for (int i = 0; i < infect.length; i++) {
            for (int j = 0; j < infect[i].length; j++) {
                infect[i][j] = "";
            }
        }
        infect[4][2] = "vaccinated";
        infect[3][2] = "vaccinated";
        infect[0][2] = "vaccinated";
        infect[0][4] = "vaccinated";
        infect[2][0] = "vaccinated";
        Recursion.infect(infect, 1, 2);
        for (int i = 0; i < infect.length; i++) {
            System.out.println();
            for (int j = 0; j < infect[i].length; j++) {
                System.out.print(infect[i][j]);
            }
        }
        

        String [] [] infects = new String [2][2];
        for (int i = 0; i < infects.length; i++) {
            for (int j = 0; j < infects[i].length; j++) {
                infects[i][j] = "";
            }
        }
        infects[1][1] = "vaccinated";
        Recursion.infect(infects, 1, 1);
        for (int i = 0; i < infects.length; i++) {
            System.out.println();
            for (int j = 0; j < infects[i].length; j++) {
                System.out.print(infects[i][j]);
            }
        }

    }

    public static void TestPrintSubsets() {
        Recursion.printSubsets("a");
        Recursion.printSubsets("abc");
    }

    public static void TestPrintPermutations() {
        Recursion.printPermutations("a");
        Recursion.printPermutations("abcd");
    }

    public static void TestTowerOfHanoi() {
        Recursion.solveHanoi(1);
        Recursion.solveHanoi(3);
    }

    public static void TestMergeSort() {
        int[] ints = {86, 41, 100, 10, 72, 74, 50, 
            59, 8, 44, 23, 9, 28, 98, 82, 76, 24, 
            18, 31, 26, 30, 35, 60, 13, 69, 96, 57, 
            67, 3, 87, 93, 73, 25, 4, 62, 27, 78, 29, 
            94, 81, 68, 6, 66, 88, 65, 79, 80, 42, 46, 
            75, 89, 22, 43, 32, 70, 45, 5, 21, 92, 55, 
            20, 54, 16, 63, 99, 14, 83, 19, 91, 36, 33, 
            90, 49, 85, 77, 97, 95, 38, 47, 2, 11, 39, 
            52, 84, 71, 51, 56, 40, 61, 1, 58, 34, 48, 
            37, 15, 12, 64, 53, 7, 17};
        // int[] ints = {2, 6, 4, 7, 8, 3, 9, 0};
        int[] one = {1};
        Recursion.mergeSort(ints);
        for (int i = 0; i < ints.length; i++) {
            System.out.println(ints[i]);
        }
        Recursion.mergeSort(one);
        for (int i = 0; i < one.length; i++) {
            System.out.println(one[i]);
        }
    }

    public static void TestQuickSort() {
        // int[] ints = {86, 41, 100, 10, 72, 74, 50, 
        //     59, 8, 44, 23, 9, 28, 98, 82, 76, 24, 
        //     18, 31, 26, 30, 35, 60, 13, 69, 96, 57, 
        //     67, 3, 87, 93, 73, 25, 4, 62, 27, 78, 29, 
        //     94, 81, 68, 6, 66, 88, 65, 79, 80, 42, 46, 
        //     75, 89, 22, 43, 32, 70, 45, 5, 21, 92, 55, 
        //     20, 54, 16, 63, 99, 14, 83, 19, 91, 36, 33, 
        //     90, 49, 85, 77, 97, 95, 38, 47, 2, 11, 39, 
        //     52, 84, 71, 51, 56, 40, 61, 1, 58, 34, 48, 
        //     37, 15, 12, 64, 53, 7, 17};
        int[] ints = {2, 6, 4, 7, 8, 3, 9, 0};
        Recursion.quickSort(ints);
        for (int i = 0; i < ints.length; i++) {
            System.out.println(ints[i]);
        }
        int[] one = {3};
        Recursion.quickSort(one);
        for (int i = 0; i < one.length; i++) {
            System.out.println(one[i]);
        }
    }

    public static void TestScavHunt() {
        int[] times = {3, 7, 9};
        int[] points = {10, 15, 10};
        int[] point = {4};
        int[] time = {0};
        System.out.println(Recursion.scavHunt(times, points));
        System.out.println(Recursion.scavHunt(time, point));
    }
}
