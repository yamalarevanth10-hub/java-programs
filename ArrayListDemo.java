import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        // Creating ArrayList
        ArrayList<String> students = new ArrayList<>();

        // ADD elements
        students.add("Revanth");
        students.add("Vandy");
        students.add("Pavan");
        students.add("Amu");

        System.out.println("Original List: " + students);

        // GET element
        System.out.println("Student at index 1: " + students.get(1));

        // SET element (replace value)
        students.set(2, "Sneha");
        System.out.println("After set(): " + students);

        // REMOVE element
        students.remove(3);
        System.out.println("After remove(): " + students);

        // SIZE of list
        System.out.println("Total students: " + students.size());
    }
}
