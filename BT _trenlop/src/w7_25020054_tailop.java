
import java.util.*;

class Result {

    public static List<Double> runningMedian(List<Integer> a) {

        List<Double> result = new ArrayList<>();

        PriorityQueue<Integer> lower =
                new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> upper =
                new PriorityQueue<>();

        for (int num : a) {

            if (lower.isEmpty() || num <= lower.peek()) {
                lower.offer(num);
            } else {
                upper.offer(num);
            }

            if (lower.size() > upper.size() + 1) {
                upper.offer(lower.poll());
            } else if (upper.size() > lower.size()) {
                lower.offer(upper.poll());
            }

            if (lower.size() == upper.size()) {
                double median =
                        ((double) lower.peek() + upper.peek()) / 2.0;
                result.add(median);
            } else {
                result.add((double) lower.peek());
            }
        }

        return result;
    }
}

class Solution {

    public static void test1() {
        List<Integer> a = Arrays.asList(12, 4, 5, 3, 8, 7);

        List<Double> result = Result.runningMedian(a);

        System.out.println("Test 1:");
        for (double median : result) {
            System.out.printf(Locale.US, "%.1f%n", median);
        }
    }

    public static void test2() {
        List<Integer> a = Arrays.asList(7, 3, 5, 2);

        List<Double> result = Result.runningMedian(a);

        System.out.println("Test 2:");
        for (double median : result) {
            System.out.printf(Locale.US, "%.1f%n", median);
        }
    }

    public static void main(String[] args) {
        test1();

        System.out.println();

        test2();
    }
}
