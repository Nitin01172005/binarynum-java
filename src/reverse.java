import java.util.Scanner;

public class reverse {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original_n = n;
        int a =0;

        while(n>0)


        {
            a = a*10 +(n%10);
            n/=10;
        }
        System.out.println("reverse of" + original_n + "=" + a );
    }
}
