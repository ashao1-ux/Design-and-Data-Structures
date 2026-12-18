public class Tester {
    public static void main(String[] args) {
        MyBST tree = new MyBST<>();
        int [] list = {84, 17, 68, 60, 77, 1, 57, 61, 50, 79, 35, 95, 43, 22, 86, 90, 26, 76, 50, 90, 4, 25};
        for (int i : list) {
            tree.add(i);
        }
        System.out.println(tree.getRoot());
        System.out.println(tree.getRoot().getLeft());
        System.out.println(tree.getRoot().getRight());
        System.out.println(tree.contains(1));
        System.out.println(tree.contains(86));
        System.out.println(tree.remove(86));
        System.out.println(tree.contains(86));
        System.out.println(tree.getRoot().getRight().getRight());





    }
}


