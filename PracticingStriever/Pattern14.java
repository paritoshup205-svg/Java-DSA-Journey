package Java_Dsa.PracticingStriever;

import java.util.Scanner;

public class Pattern14 {
    public static void main(String[] args) {
        System.out.print("Enter the value of n :");
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int a = 0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print((char)(j+64)+(" "));
            }
            System.out.println();
        }
    }
}
