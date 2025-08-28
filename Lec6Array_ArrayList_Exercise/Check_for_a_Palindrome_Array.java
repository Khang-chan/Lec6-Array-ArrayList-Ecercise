
public class Check_for_a_Palindrome_Array {
    static boolean isPal(int[] arr){
        int i=0,j=arr.length-1;
        while(i<j){
            if(arr[i]!=arr[j]) return false;
            i++; j--;
        }
        return true;
    }
    public static void main(String[] args){
        int[] a={1,2,3,2,1};
        int[] b={1,2,3,4,5};
        System.out.println(isPal(a));
        System.out.println(isPal(b));
    }
}
