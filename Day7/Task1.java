
import java.util.Arrays;
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter sentence 1: ");
        String str1 = sc.nextLine();
        System.out.print("enter sentence 2: ");
        String str2 = sc.nextLine();
        str1= str1.replace(" ", "").toLowerCase();
        str2 = str2.replace(" ", "").toLowerCase();
        char[] a = str1.toCharArray();
        char[] b = str2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        if (Arrays.equals(a, b)) {
            System.out.println("both sentences are anagrams");
        } else {
            System.out.println("both sentences are not anagrams");
        }

        sc.close();
    }
}
