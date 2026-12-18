import java.awt.Graphics;

/**
 * Implements the list of messages for teletext
 */
public class TeletextList
{
  private ListNode2 heading, topNode;

  /**
   * Creates a circular list of headlines.
   * First creates a circular list with one node, "Today's headlines:".
   * Saves a reference to that node in heading.
   * Adds a node holding an empty string before heading
   * and another node holding an empty string after heading.
   * Appends all the strings from headlines to the list, after
   * the blank line that follows heading,
   * preserving their order.  Sets topNode equal to heading.
   */
  public TeletextList(String[] headlines)
  {
    // YOUR CODE HERE
    this.heading = new ListNode2("Today's headlines:");
    ListNode2 blankBefore = new ListNode2("");
    ListNode2 blankAfter = new ListNode2("");
    heading.setNext(blankAfter);
    heading.setPrevious(blankBefore);
    blankBefore.setNext(heading);
    blankAfter.setPrevious(heading);
    blankBefore.setPrevious(blankAfter);
    blankAfter.setNext(blankBefore);
    for (int i = 0; i < headlines.length; i++) {
      addAfter(blankAfter, headlines[i]);
      blankAfter = blankAfter.getNext(); 
    }
    topNode = heading;
  }

  /**
   * Inserts a node with msg into the headlines list after the blank
   * line that follows heading.
   */
  public void insert(String msg)
  {
    // YOUR CODE HERE
    ListNode2 current = heading.getNext();
    addAfter(current, msg);
    
  }

  /**
   * Deletes the node that follows topNode from the headlines list,
   * unless that node happens to be heading or the node before or after
   * heading that holds a blank line.
   */
  public void delete()
  {
    // YOUR CODE HERE
    if (topNode.getNext() != heading && topNode.getPrevious() != heading 
      && topNode != heading.getPrevious() && topNode != heading.getNext()) {
      ListNode2 node = topNode.getNext();
      node.getPrevious().setNext(node.getNext());
    }
  }

  /**
   * Scrolls up the headlines list, advancing topNode to the next node.
   */
  public void scrollUp()
  {
    // YOUR CODE HERE
    topNode = topNode.getNext();
  }

  /**
   * Adds a new node with msg to the headlines list before a given node.
   * Returns a reference to the added node.
   */
  private ListNode2 addBefore(ListNode2 node, String msg)
  {
    // YOUR CODE HERE
    ListNode2 newNode = new ListNode2(msg);
    ListNode2 previous = node.getPrevious();
    node.setPrevious(newNode);
    previous.setNext(newNode);
    newNode.setNext(node);
    newNode.setPrevious(previous);
    return newNode;
  }

  /**
   * Adds a new node with msg to the headlines list after a given node.
   * Returns a reference to the added node.
   */
  private ListNode2 addAfter(ListNode2 node, String msg)
  {
    // YOUR CODE HERE
    ListNode2 newNode = new ListNode2(msg);
    ListNode2 next = node.getNext();
    next.setPrevious(newNode);
    node.setNext(newNode);
    newNode.setNext(next);
    newNode.setPrevious(node);
    return newNode;
  }

  /**
   * Removes a given node from the list.
   */
  private void remove(ListNode2 node)
  {
    // YOUR CODE HERE
    ListNode2 previous = node.getPrevious();
    ListNode2 after = node.getNext();
    previous.setNext(after);
    after.setPrevious(previous); 
  }

  /**
   * Draws nLines headlines in g, starting with topNode at x, y
   * and incrementing y by lineHeight after each headline.
   */
  public void draw(Graphics g, int x, int y, int lineHeight, int nLines)
  {
    ListNode2 node = topNode;
    for (int k = 1; k <= nLines; k++)
    {
      g.drawString((String)node.getValue(), x, y);
      y += lineHeight;
      node = node.getNext();
    }
  }
}
