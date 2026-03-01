import java.util.ArrayList;

public class ListMethodsDemo {
    public static void main(String[] args) {

        // Create a list
        ArrayList<String> list = new ArrayList<>();

        // add() → Adds elements
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("Original List: " + list);

        // get() → Access element at index
        String item = list.get(1);
        System.out.println("Element at index 1: " + item);

        // set() → Replace element at index
        list.set(1, "Mango");
        System.out.println("After replacing index 1: " + list);

        // remove() → Remove element at index
        list.remove(0);
        System.out.println("After removing index 0: " + list);

        // size() → Number of elements
        int size = list.size();
        System.out.println("Size of list: " + size);
    }
}
