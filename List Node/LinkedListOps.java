import java.util.ArrayList;

public class LinkedListOps {
//returns whether or not the singly linked list which begins at "start" has a
// loop in it (ie one of the nodes points to an earlier node in the list)
// public static boolean hasLoop(ListNode start) {
// ArrayList<ListNode> seenListNodes = new ArrayList<>();
// for (ListNode node = start; node != null; node = node.getNext()) {
// if (seenListNodes.contains(node)) {
// return true;
// }
// seenListNodes.add(node);
// }
// return false;
// }
    public static void removeValue(ListNode node) {
    // remove nodes value from any Linked List it might be in
    //precondition: there is at least one value after this node's value
        node.setValue(node.getNext().getValue());
        node.setNext(node.getNext().getNext());
    }
    public static void printListInReverse(ListNode head) {
        
    }
}


