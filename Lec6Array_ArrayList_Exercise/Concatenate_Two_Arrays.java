
import java.util.Arrays;
public class Concatenate_Two_Arrays {
    static int[] concat(int[] a, int[] b) {
        int[] res=new int[a.length+b.length];
        for(int i=0;i<a.length;i++) res[i]=a[i];
        for(int j=0;j<b.length;j++) res[a.length+j]=b[j];
        return res;
    }
    public static void main(String[] args) {
        int[] a={1,2,3}, b={4,5,6};
        System.out.println(Arrays.toString(concat(a,b)));
    }
}
