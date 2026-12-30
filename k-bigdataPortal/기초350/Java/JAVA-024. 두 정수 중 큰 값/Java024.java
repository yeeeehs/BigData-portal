import java.util.*;

public class Java024 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a >= b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }
        sc.close();
    }
}