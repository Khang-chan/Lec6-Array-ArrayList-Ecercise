
import java.util.ArrayList;
import java.util.Arrays;
public class Convert_Between_Array_and_ArrayList {
    static ArrayList<String> arrayToList(String[] arr){
        ArrayList<String> list=new ArrayList<>();
        for(String s:arr) list.add(s);
        return list;
    }
    static String[] listToArray(ArrayList<String> list){
        return list.toArray(new String[0]);
    }
    public static void main(String[] args){
        String[] arr={"Ann","Bob"};
        System.out.println(arrayToList(arr));
        ArrayList<String> l=new ArrayList<>(Arrays.asList("Cat","Dog"));
        System.out.println(Arrays.toString(listToArray(l)));
    }
}
