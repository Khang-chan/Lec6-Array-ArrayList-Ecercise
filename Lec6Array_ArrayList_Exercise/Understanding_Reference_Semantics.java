
import java.util.Arrays;
public class Understanding_Reference_Semantics {
    public static void main(String[] args){
        int[] arr1={10,20,30};
        int[] arr2=arr1;
        arr2[0]=99;
        System.out.println("arr1="+Arrays.toString(arr1));
        System.out.println("arr2="+Arrays.toString(arr2));
    }
}
