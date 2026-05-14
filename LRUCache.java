import java.util.Scanner;
public class LRUCache 
{
    private DoublyLinkedList dll;
    private HashTable ht;
    int size;
    public LRUCache(int size) 
    {
        try
        {
            if( size <= 0)
                throw new IllegalArgumentException("Capacity should not be zero or negative!\nEnter a valid value: ");
        }
        catch(IllegalArgumentException e)
        {
            Scanner input = new Scanner(System.in);
            while(size <= 0)
            {
                System.out.print(e.getMessage());
                size = input.nextInt();
            }
        }
        this.size = size;
        dll = new DoublyLinkedList();
        ht = new HashTable(size);        
    }
    public int get(int key) 
    {
        Node node = ht.search(key);
        if(node == null) 
        {
            return -1;
        }  
        dll.moveNodeFront(node);
        return node.value;
    }
    public void put(int key, int value){
        Node node = ht.search(key);
        if(node !=null){
            node.value=value;
            dll.moveNodeFront(node);
            return;
        }
        if(ht.isFull()){
            Node last = dll.removeLeastUsed();
            ht.delete(last.key);
        }
        Node New = new Node(key,value);
        ht.insert(New);
        dll.addToFront(New);
    }
    public void display() 
    {
        if(ht.isEmpty() && dll.head == null) 
        {
            System.out.println("Cache is empty.");
            return;
        }
        Node temp = dll.head;
        System.out.println("Most recently used -> Least recently used");
        while(temp != null) 
        {
            System.out.println("Key : " + temp.key + ", Value : " + temp.value);
            temp = temp.next;
        }        
    }    
    public void remove(int key) 
    {
        if(ht.isEmpty() && dll.head == null) 
        {
            System.out.println("Cache is empty.");
            return;
        }        
        Node n = ht.delete(key);
        if(n != null)
            dll.removeNode(n);
    }
}