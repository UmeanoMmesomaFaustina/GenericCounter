import java.util.*;
import java.util.function.Predicate;

public class ElementCounter {
    public static <T> int count(Collection<T> collection, Predicate<T> predicate) {
        int count = 0;
        for (T element : collection) {
            if (predicate.test(element)) {
                count++;
            }
        }
        return count;
    }

    public static boolean isOdd(Integer num) {
        return num % 2 != 0;
    }

    public static boolean isPrime(Integer num) {
        if (num <= 1)
            return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static boolean isPalindrome(Integer num) {
        String s = num.toString();
        return s.equals(new StringBuilder(s).reverse().toString());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 6, 7, 40, 55, 64, 81, 3, 9, 95, 62, 11);

        int oddCount = count(numbers, ElementCounter::isOdd);
        StringJoiner oddJoiner = new StringJoiner(", ");
        for (Integer e : numbers) {
            if (isOdd(e)) {
                oddJoiner.add(e.toString());
            }
        }
        System.out.println("Odd numbers " + oddCount + " in total: " + oddJoiner);

        int primeCount = count(numbers, ElementCounter::isPrime);
        StringJoiner primeJoiner = new StringJoiner(", ");
        for (Integer e : numbers) {
            if (isPrime(e)) {
                primeJoiner.add(e.toString());
            }
        }
        System.out.println("Prime numbers " + primeCount + " in total: " + primeJoiner);

        int palindromeCount = count(numbers, ElementCounter::isPalindrome);
        StringJoiner palindromeJoiner = new StringJoiner(", ");
        for (Integer e : numbers) {
            if (isPalindrome(e)) {
                palindromeJoiner.add(e.toString());
            }
        }
        System.out.println("Palindrome  numbers " + palindromeCount + " in total: " + palindromeJoiner);
    }
}