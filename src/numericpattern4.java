import java.util.Scanner;

public class numericpattern4 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int a = sc.nextInt();
            for (int i = 1; i <= a; i++) {
                // print a-1 spaces
                for (int j = 1; j <= (a - i); j++) {
                    System.out.print(" ");
                }
             // print 1 to i
                for (int k =1;k<=i;k++){
                    System.out.print(k);
                }
                //print 1-i to 1

                for (int l =i-1;l>=1;l--)
                {
                    System.out.print(l);
                }
                System.out.println();
            }
        }
    }
