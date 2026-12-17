package Java_Dsa.Arrays.MultiDimensional_Arrays;
import java.util.Scanner;

public class searchInTwoDArray {
    //  public static void searchMatrix(int[][] matrix, int target) {
    //     for(int i = 0; i<matrix.length ;i++){
    //         for(int j = 0 ; j<matrix[0].length ;j++){
    //             if(matrix[i][j]==target){
    //                 System.out.println("True");
    //                 return;
    //             }
    //         }
    //     }
    // }
    public static void main(String[] args) {
        System.out.println("Enter the target : ");

        Scanner sc = new Scanner(System.in);

        int target = sc.nextInt();

        int [][] arr = {{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,20},{10,13,14,17,24},{18,21,23,26,30}};

        // searchMatrix(arr,Target);
       int n = arr[0].length;
int m = arr.length;

int i = 0;
int j = n - 1;

while(j >= 0 && i < m) {

    if(arr[i][j] > target) {
        j--;
    }
    else if(arr[i][j] < target) {
        i++;
    }
    else {
        System.out.println("Found");
        return;
    }
}

System.out.println("Not Found");
    }
}
