package Java_Dsa.PracticingStriever;

import java.util.Scanner;

public class Pattern22 {
    public static void main(String[] args) {
        System.out.print("Enter the value of n :");
        Scanner ss = new Scanner(System.in);
        int n = ss.nextInt();
        int size = 2*n-1;
        for(int i=0;i<=size;i++){
            for(int j=0;j<=size;j++){
                int top = i;
                int left = j;
                int right = 2*n-2-j;
                int botton  = 2*n-2-i;

                int min = Math.min(Math.min(top, botton),Math.min(right, left));
                System.out.print((n-min)+" ");
            }
            System.out.println();
        }
}
}
