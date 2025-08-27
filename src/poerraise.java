import java.util.Scanner;

public class poerraise {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println("enter the power");
        int b= sc.nextInt();
        int ans = 1;
        for (int i=1;i<=b;i++){
            ans=ans*a;


        }
        System.out.println("answer is " + " = " + ans);
    }
}
