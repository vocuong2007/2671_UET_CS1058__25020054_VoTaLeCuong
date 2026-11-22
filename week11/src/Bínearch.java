import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Binsearch {

    // Lớp đại diện cho mỗi phần tử gồm: giá trị số nguyên và thứ tự nhập vào
    static class Node implements Comparable<Node> {
        int val;
        int index;

        Node(int val, int index) {
            this.val = val;
            this.index = index;
        }

        @Override
        public int compareTo(Node other) {
            if (this.val != other.val) {
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.index, other.index);
        }
    }

    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> result = new ArrayList<>();
        TreeSet<Node> tree = new TreeSet<>();
        Node mid = null; // Con trỏ luôn giữ phần tử đứng giữa (hoặc phần tử giữa bên trái nếu số lượng chẵn)

        for (int i = 0; i < a.size(); i++) {
            Node curr = new Node(a.get(i), i);
            tree.add(curr);

            int size = tree.size();

            if (size == 1) {
                mid = curr;
            } else if (size % 2 == 0) {
                // Trước khi thêm có lẻ phần tử -> sau khi thêm có chẵn phần tử (2k)
                // Nếu phần tử mới nhỏ hơn mid, mid cũ bị đẩy sang phải 1 vị trí nên phải lùi mid sang trái
                if (curr.compareTo(mid) < 0) {
                    mid = tree.lower(mid);
                }
            } else {
                // Trước khi thêm có chẵn phần tử -> sau khi thêm có lẻ phần tử (2k + 1)
                // Nếu phần tử mới lớn hơn mid, mid phải tiến sang phải 1 vị trí để vào đúng chính giữa
                if (curr.compareTo(mid) > 0) {
                    mid = tree.higher(mid);
                }
            }

            // Tính giá trị trung vị hiện tại
            if (size % 2 == 1) {
                result.add((double) mid.val);
            } else {
                Node rightMid = tree.higher(mid);
                double median = ((double) mid.val + rightMid.val) / 2.0;
                result.add(median);
            }
        }

        return result;
    }
}

class Bin {

    public static void main(String[] args) throws IOException {

        BufferedReader bufferedReader =
                new BufferedReader(new InputStreamReader(System.in));

        BufferedWriter bufferedWriter =
                new BufferedWriter(
                        new FileWriter(System.getenv("OUTPUT_PATH"))
                );

        int aCount = Integer.parseInt(
                bufferedReader.readLine().trim()
        );

        List<Integer> a = IntStream.range(0, aCount)
                .mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().trim();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(Integer::parseInt)
                .collect(toList());

        List<Double> result = Binsearch.runningMedian(a);

        bufferedWriter.write(
                result.stream()
                        .map(value -> String.format(Locale.US, "%.1f", value))
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}