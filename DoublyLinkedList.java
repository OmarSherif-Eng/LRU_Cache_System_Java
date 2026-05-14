//addToFront(node) , public void removeNode(node) , removeNode(node) , moveNodeFront(node) , removeLeastUsed() 
public class DoublyLinkedList 
{
    Node head;
    Node tail;
    public DoublyLinkedList() 
    {
        head = null;
        tail = null;
    }
    public void addToFront(Node node) 
    {
        if (head == null)
        {
            head = node;
            tail = node;
            node.next = null;
            node.prev = null;
        }
        else
        {
            node.next = head;
            node.prev = null;
            head.prev = node;
            head = node;
        }
    } 
    public void removeNode(Node node)
    {
        if (head == null) return;
        if (node == head && node == tail)
        {
            head = null;
            tail = null;
        }
        else if(node == head)
        {
            head = head.next;
            head.prev = null;
        }
        else if (node == tail)
        {
            tail = tail.prev;
            tail.next = null;
        }
        else
        {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }
        node.prev = null;
        node.next = null;
    }
    public void moveNodeFront(Node node)
    {
        removeNode(node);
        addToFront(node);
    }
    public Node removeLeastUsed() 
    {
        if (tail == null) {return null;}
        Node oldest = tail;
        removeNode(oldest);
        return oldest;
    }
}