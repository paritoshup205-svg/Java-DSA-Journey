package Java_Dsa.PracticingStriever;

import java.util.Scanner;

public class Pattern21 {
    public static void main(String[] args) {
        System.out.print("Enter the value of n :");
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==1||i==n||j==1||j==n){
                    System.out.print("*"+" ");
                } else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
