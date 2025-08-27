import java.util.Scanner;

public class countdigits {
    public static void main(String[] args) {
        System.out.println("enter number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int numofDigits = 0;
        int original_n = n;


        while(n>0){
            n=n/10;
            numofDigits++; // numofDigits = numofDigits +1

        }
        System.out.println(" Number of Digits in " + original_n +"=" + numofDigits);
    }

}
