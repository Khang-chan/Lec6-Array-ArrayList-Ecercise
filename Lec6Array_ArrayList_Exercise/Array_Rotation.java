
import java.util.Arrays;
public class Array_Rotation {
    static void rotate(int[] arr,int k){
        k%=arr.length;
        for(int i=0;i<k;i++){
            int first=arr[0];
            for(int j=0;j<arr.length-1;j++) arr[j]=arr[j+1];
            arr[arr.length-1]=first;
        }
    }
    public static void main(String[] args){
        int[] a={1,2,3,4,5,6,7};
        rotate(a,3);
        System.out.println(Arrays.toString(a));
    }
}
