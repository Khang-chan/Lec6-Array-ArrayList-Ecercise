
import java.util.ArrayList;
import java.util.Arrays;
public class Remove_Duplicate_Elements {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,3,2,1,4,3,5));
        ArrayList<Integer> res = new ArrayList<>();
        for (int i : list) if (!res.contains(i)) res.add(i);
        System.out.println(res);
    }
}
