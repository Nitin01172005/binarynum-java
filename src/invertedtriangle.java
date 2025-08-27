import java.util.Scanner;

public class invertedtriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        for (int i = 1; i <= a; i++) {
            // print a-1 spaces
            for (int j = 1; j <= (a - i); j++) {
                System.out.print(" ");
            }
            // print 2i-1
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}