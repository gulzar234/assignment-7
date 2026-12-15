import java.util.Scanner;
import java.util.ArrayList;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();

        int count = 0;

        for (int i = 0; i < n; i++) {
            String word = sc.next();

            list.add(word);

            if (word.startsWith("A")) {
                count++;
            }
        }

        System.out.println(count);
    }
}