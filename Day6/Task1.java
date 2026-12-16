
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter the order of matrix: ");
        n = sc.nextInt();
        double[][] a = new double[n][2 * n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextDouble();
            }
            a[i][i + n] = 1;
        }
        for (int i = 0; i < n; i++) {
            double pivot = a[i][i];
            if (pivot == 0) {
                System.out.println("Inverse does not exist.");
                return;
            }
            for (int j = 0; j < 2 * n; j++) {
                a[i][j] = a[i][j] / pivot;
            }
           
        }
        System.out.println("Inverse of matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = n; j < 2 * n; j++) {
                System.out.printf("%.2f ", a[i][j]);
            }
            System.out.println();
        }
        sc.close();
    }
}
