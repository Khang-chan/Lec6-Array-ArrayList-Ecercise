
import java.util.Arrays;
public class Swap_Two_Elements_in_an_Array {
    static void swap(int[] arr, int i, int j) {
        int tmp = arr[i]; arr[i]=arr[j]; arr[j]=tmp;
    }
    public static void main(String[] args) {
        int[] arr={10,20,30};
        swap(arr,0,2);
        System.out.println(Arrays.toString(arr));
    }
}
