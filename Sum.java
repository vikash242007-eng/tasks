public class Sum  {
 public static void main(String[] args) {

   int[] n = {2, -9, 0, 5, 12, -25, 22, 9, 8, 12};
   int sum = 0;
   Double average;
   for (int number: n) {
     sum += number;
   }
   int arrayLength = n.length;
   average =  ((double)sum / (double)arrayLength);
   System.out.println("Sum = " + sum);
   System.out.println("Average = " + average);
 }
}