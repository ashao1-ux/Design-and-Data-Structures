package Unit1;

import java.util.ArrayList;

public class Tester {
    public static void main(String[] args) {
        // TestToString();
        // System.out.println("done");
        // TestAdd();
        // System.out.println("done");
        // // TestRemoveIndex();
        // System.out.println("done");
        MyArrayList<String> bob = new MyArrayList<>();
        bob.add("b");
        bob.add("hi");
        bob.add(null);
        bob.add("a");
        bob.remove(0);
        System.err.println(bob.toString());
    }

    // public static void TestToString() {
    // MyArrayList<String> bob = new MyArrayList<>();
    // for (int i = 0; i < 10000000; i++) {
    // bob.add("a");
    // }
    // String stringy = bob.toString();
    // System.out.println(stringy.length());
    // }

    // public static void TestAdd() {
    // MyArrayList<String> bob = new MyArrayList<>(2);
    // for (int i = 0; i < 10000000; i++) {
    // bob.add(0, "a");
    // }
    // System.out.println("Done");
    // }

    // public static void TestRemove() {
    // MyArrayList<String> bob = new MyArrayList<>();
    // for (int i = 0; i < 10000000; i++) {
    // bob.add("a");
    // }
    // for (int i = 0; i < 10000000; i++) {
    // bob.remove(i);
    // }

}
