
public class Find_the_Maximum_and_Minimum_Value_Array {
    public static void main(String[] args) {
        int[] arr = {12, 49, -2, 26, 5};
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}
