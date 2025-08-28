
import java.util.Scanner;
public class Count_Occurrences {
    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 5, 2, 5};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int x = sc.nextInt();
        int count = 0;
        for (int i : arr) if (i == x) count++;
        System.out.println(x + " appears " + count + " times.");
        sc.close();
    }
}
