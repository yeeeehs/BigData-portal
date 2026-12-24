import java.util.*;

public class Java017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        
        double result = a * a * 3.141592653589793;
        
        System.out.printf("%.2f%n", result);

        sc.close();
    }
}