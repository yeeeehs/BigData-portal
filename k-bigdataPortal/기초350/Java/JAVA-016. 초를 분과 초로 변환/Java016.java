import java.util.*;

public class Java016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();

        int minute = a / 60;
        int second = a % 60;

        System.out.printf(minute + "분 " + second + "초");

        sc.close();
    }
}