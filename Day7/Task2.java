
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a sentence: ");
        String str = sc.nextLine();
        int i = str.length() - 1;
        while (i >= 0 && str.charAt(i) == ' ') {
            i--;
        }
        while (i >= 0 && str.charAt(i) != ' ') {
            i--;
        }
        String result = str.substring(0, i + 1).trim();
        System.out.println("after removing last word: " + result);

        sc.close();
    }
}
