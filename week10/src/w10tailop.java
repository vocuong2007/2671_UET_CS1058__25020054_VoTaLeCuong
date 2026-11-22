import java.util.Scanner;

public class w10tailop {

    static class Result {
        int minVal;
        int maxVal;

        Result(int minVal, int maxVal) {
            this.minVal = minVal;
            this.maxVal = maxVal;
        }
    }

    public static Result findMinMax(int[] A, int left, int right) {

        if (left == right) {
            return new Result(A[left], A[left]);
        }

        if (right == left + 1) {
            if (A[left] < A[right]) {
                return new Result(A[left], A[right]);
            } else {
                return new Result(A[right], A[left]);
            }
        }

        int mid = left + (right - left) / 2;

        Result leftResult = findMinMax(A, left, mid);
        Result rightResult = findMinMax(A, mid + 1, right);

        int finalMin = Math.min(leftResult.minVal, rightResult.minVal);
        int finalMax = Math.max(leftResult.maxVal, rightResult.maxVal);

        return new Result(finalMin, finalMax);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so luong phan tu n: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Day so khong hop le!");
            scanner.close();
            return;
        }

        int[] A = new int[n];
        System.out.println("Nhap " + n + " so nguyen:");
        for (int i = 0; i < n; i++) {
            A[i] = scanner.nextInt();
        }

        Result result = findMinMax(A, 0, n - 1);

        System.out.println("\nGia tri nho nhat (Min): " + result.minVal);
        System.out.println("Gia tri lon nhat (Max): " + result.maxVal);

        scanner.close();
    }
}