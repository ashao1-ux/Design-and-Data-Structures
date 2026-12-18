public class ListNodeTester {
    public static void main(String[] args) {
        // testIndexOf();
        // testString();
        // testContains();
        // testAddObj();
        testRemove();
        
        

    }

    public static void testString() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        System.out.println("Empty List: " + list.toString()); 
        list.add("a");
        // list.add(null);
        System.out.println("One Item: " + list.toString());
        // list.add("b");
        list.add(null);
        System.out.println("More Items: " + list.toString());
    }

    public static void testContains() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        System.out.println("Empty List: " + list.contains(null));
        list.add("a");
        System.out.println("One Item: " + list.contains(null));
        // list.add(null);
        list.add(null);
        System.out.println("More Items: " + list.contains(null));
    }

    public static void testIndexOf() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        System.out.println("Empty List: " + list.indexOf(null));
        list.add(null);
        System.out.println("One Item: " + list.indexOf(null));
        // list.add("a");
        list.add(null);
        System.out.println("More Items: " + list.indexOf(null));
    }

    public static void testAddObj() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.add(0, null);
        System.out.println(list.toString());
        list.add(1, "b");
        System.out.println(list.toString() + list.getTail().getValue());
        list.add(1, "a");
        System.out.println(list.toString());
        list.add(3, null);
        System.out.println(list.toString() + list.getTail().getValue());
    }

    public static void testRemove() {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        list.add(0, null);
        System.out.println();
        // list.remove(0);
        list.add(0, "b");
        System.out.println(list.toString() + list.size());
        list.remove(1);
        System.out.println(list.toString());
        list.remove(0);
        System.out.println(list.toString() + list.size());
    }
}
