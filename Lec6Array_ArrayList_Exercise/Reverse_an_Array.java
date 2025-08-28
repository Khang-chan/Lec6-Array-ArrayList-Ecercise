
import java.util.Arrays;
public class Reverse_an_Array {
    public static void main(String[] args) {
        int[] arr = {11, 42, -5, 27, 0, 89};
        for (int i = 0; i < arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        System.out.println("Reversed: " + Arrays.toString(arr));
    }
}
