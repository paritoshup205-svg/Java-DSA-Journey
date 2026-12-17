package Java_Dsa.PracticingStriever;

import java.util.Scanner;

public class Pattern18 {
    public static void main(String[] args) {
        System.out.print("Enter the value of n :");
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int a = 0;
        for(int i=n;i>=1;i--){
            for(int j=i;j<=n;j++){
                System.out.print((char)(j+64)+(" "));
            }
            System.out.println();
        }
    }
}
