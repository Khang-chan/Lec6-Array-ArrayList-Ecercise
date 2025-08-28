
import java.util.ArrayList;
import java.util.Arrays;
public class Find_Common_Elements {
    static ArrayList<String> common(ArrayList<String> a, ArrayList<String> b){
        ArrayList<String> res=new ArrayList<>();
        for(String s:a) if(b.contains(s)&&!res.contains(s)) res.add(s);
        return res;
    }
    public static void main(String[] args){
        ArrayList<String> a=new ArrayList<>(Arrays.asList("Apple","Orange","Mango"));
        ArrayList<String> b=new ArrayList<>(Arrays.asList("Grape","Orange","Pineapple","Apple"));
        System.out.println(common(a,b));
    }
}
