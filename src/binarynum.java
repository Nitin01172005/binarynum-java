import java.util.Scanner;

public class binarynum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int binaray_num = sc.nextInt();

        int ans = 0;   // converted answer in decimal number
         int pw = 1;    // power of 2
        while(binaray_num>0) 
        {
            int unit_digit = binaray_num % 10;
            ans +=(unit_digit * pw);
            binaray_num /= 10;
            pw *= 2;

        }
        System.out.println(ans);
        


    }
}
