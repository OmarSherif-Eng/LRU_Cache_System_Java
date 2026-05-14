import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("\n--- LRU Cache System ---");

        System.out.print("Enter cache capacity: ");
        int capacity = input.nextInt();
        LRUCache Cache = new LRUCache(capacity);

        boolean flag = true;
        while (flag) {
            System.out.print("1. Put Data\n2. Get Data\n3. Remove Data\n4. Display\n5. Exit\nEnter your choice: ");
            int choice = input.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter the key: ");
                    int x = input.nextInt();

                    System.out.print("Enter the value: ");
                    int value = input.nextInt();

                    Cache.put(x, value);
                    break;
                case 2 : 
                    System.out.print("Enter key of wanted element: ");
                    int get = input.nextInt();
                    if(Cache.get(get)==-1)
                    {
                        System.out.println("The value isn't found!");
                        break;
                    }
                    System.out.println("The value is: "+Cache.get(get));
                    break;
                case 3:
                    System.out.print("Enter key of element you want to remove: ");
                    int remove = input.nextInt();
                    Cache.remove(remove);
                    break;
                case 4:
                    System.out.println("Loading Cache data...");
                    Cache.display();
                    break;
                case 5:
                    flag = false;
                    System.out.println("Exiting the program");
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}