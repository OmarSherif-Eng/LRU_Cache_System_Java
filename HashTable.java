//hash , isFull , isEmpty , insert , search , delete
public class HashTable
{
    int size;
    Node[] table;
    int[] keys;
    boolean[] occupied;
    boolean[] deleted;
    int count = 0;
    public HashTable(int size)
    {
        this.size = size;
        table = new Node[size];
        keys = new int[size];
        occupied = new boolean[size];
        deleted = new boolean[size];
    }
    public int hash(int key)
    {
        return Math.abs(key % size);
    }
    public boolean isFull()
    {
        return count==size;
    }
    public boolean isEmpty()
    {
        return count == 0;
    }
    public void insert(Node n)
    {
        int key = n.key;
        int value = n.value;
        int index = hash(key);
        int start = index;
        while(occupied[index])
        {
            index = (index+1)%size;
            if(start == index)
            {
                System.out.println("Hash Table is full");
                return;
            }
        }
        table[index] = n;
        keys[index] = key;
        occupied[index] = true;
        deleted[index] = false;
        count++;
        System.out.printf("Value: %d inserted with Key: %d\n",value,key);
    }
    public Node search(int key)
    {
        int index = hash(key);
        int start = index;
        while(occupied[index]||deleted[index])
        {
            if(occupied[index] && keys[index] == key)
                return table[index];
            index = (index+1)%size;
            if(start == index)
            {
                break;
            } 
        }
        return null;
    }
    public Node delete(int key)
    {
        int index = hash(key);
        int start = index;
        while(occupied[index]||deleted[index])
        {
            if(occupied[index] && keys[index] == key)
            {
                System.out.printf("Value: %d deleted\n",table[index].value);
                Node temp = table[index];
                table[index] = null;
                occupied[index] = false;
                deleted[index] = true;
                count--;
                return temp;
            }
            index = (index+1)%size;
            if(start == index)
            {
                break;
            } 
        }
        System.out.println("Not found!");
        return null;
    }
}