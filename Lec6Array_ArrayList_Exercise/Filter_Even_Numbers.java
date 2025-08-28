
import java.util.ArrayList;
public class Filter_Even_Numbers {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8};
        ArrayList<Integer> evens = new ArrayList<>();
        for (int i : arr) if (i % 2 == 0) evens.add(i);
        System.out.println(evens);
    }
}
