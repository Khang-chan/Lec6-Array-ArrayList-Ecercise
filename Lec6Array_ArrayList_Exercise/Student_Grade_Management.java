
import java.util.ArrayList;
import java.util.Collections;
public class Student_Grade_Management {
    public static void main(String[] args){
        ArrayList<Double> scores=new ArrayList<>();
        scores.add(7.5); scores.add(9.0); scores.add(5.5); scores.add(8.0);
        double sum=0;
        for(double s:scores) sum+=s;
        System.out.println("Avg="+(sum/scores.size()));
        System.out.println("Max="+Collections.max(scores));
        Collections.sort(scores,Collections.reverseOrder());
        System.out.println(scores);
    }
}
