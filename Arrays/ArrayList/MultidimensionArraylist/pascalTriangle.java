package Java_Dsa.Arrays.ArrayList.MultidimensionArraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class pascalTriangle {
    public static void main(String[] args) {
        System.out.println("Enter the number of rows : ");
        Scanner ss = new Scanner(System.in);
        int numRows = ss.nextInt();
        ArrayList <ArrayList<Integer>> result = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            ArrayList <Integer> rows = new ArrayList<>();
            int combination = 1;
            for (int j = 0; j <= i; j++) {
                rows.add(combination);
                combination = combination*(i-j)/(j+1);
            }
            result.add(rows);
        }
        System.out.println(result);
    }
}
