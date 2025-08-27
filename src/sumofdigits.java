import java.util.Scanner;

public class sumofdigits {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sumofDigits = 0;
        int original_n = n;
        while(n>0)
        {
            sumofDigits += n%10 ;

            n=n/10;

        }
        System.out.println(" sum of Digits in " + original_n +"=" + sumofDigits);
    }
}
