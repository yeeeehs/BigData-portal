import java.util.*;

public class Java023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();

        if (age >= 19) {
            System.out.println("ADULT");
        } else {
            System.out.println("MINOR");
        }
        sc.close();
    }
}