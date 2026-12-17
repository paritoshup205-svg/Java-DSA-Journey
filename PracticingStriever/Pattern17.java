package Java_Dsa.PracticingStriever;

import java.util.Scanner;

public class Pattern17 {
    public static void main(String[] args) {
        System.out.print("Enter the value of n :");
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int a = 0;
        for(int i=0;i<=n-1;i++){
            for(int j=0;j<=n-i-1;j++){
                System.out.print("  ");
            }
            for(int j=0;j<=i;j++){
                System.out.print((char)('A'+j)+" ");
            }

            for(int j=i-1;j>=0;j--){
                System.out.print((char)('A'+j)+" ");
            }
            System.out.println();
        }
    }
}
