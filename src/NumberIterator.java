
import java.util.ArrayList;
import java.util.Iterator;

public class NumberIterator {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(8);
        numbers.add(3);
        numbers.add(12);
        numbers.add(7);
        numbers.add(45);
        numbers.add(16);
        numbers.add(78);
        numbers.add(5);
        numbers.add(87);

        Iterator<Integer> iterator = numbers.iterator();

        System.out.println(numbers);

        while (iterator.hasNext()) {
            Integer num = iterator.next();

            if ( num > 30) {
                iterator.remove();
            }
        }
        System.out.println(numbers);


    }

}