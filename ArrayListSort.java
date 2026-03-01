import java.util.ArrayList;
import java.util.Collections;


public class ArrayListSort {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        Collections.sort(numbers);
	for (int i : numbers){

        System.out.println(i);
	}
    }
}
