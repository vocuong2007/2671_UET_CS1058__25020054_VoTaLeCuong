import java.util.Scanner;

class soh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        for (int i = 0; i < n - 1; i++) {
            int max = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] > a[max]) max = j;
            }
            int temp = a[i]; a[i] = a[max]; a[max] = temp;
        }

        int h = 0;
        while (h < n && a[h] >= h + 1) {
            h++;
        }

        System.out.println(h);
    }
}