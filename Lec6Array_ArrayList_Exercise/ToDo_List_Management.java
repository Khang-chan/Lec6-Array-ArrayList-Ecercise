
import java.util.ArrayList;
import java.util.Scanner;
public class ToDo_List_Management {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1.Add 2.View 3.Remove 4.Exit");
            int choice = sc.nextInt(); sc.nextLine();
            if (choice == 1) {
                System.out.print("Task: ");
                list.add(sc.nextLine());
            } else if (choice == 2) {
                System.out.println(list);
            } else if (choice == 3) {
                System.out.print("Index: ");
                int idx = sc.nextInt();
                if (idx >=0 && idx < list.size()) list.remove(idx);
            } else break;
        }
        sc.close();
    }
}
